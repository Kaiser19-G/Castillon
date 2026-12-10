import React, { useEffect, useState } from 'react';
import {
  Alert, Button, Dialog, DialogActions, DialogContent, DialogTitle, Grid, MenuItem, TextField, Zoom
} from '@mui/material';
import FkSelect from './FkSelect';
import ImageUpload from './ImageUpload';

function initialValue(field, isEdit) {
  if (!isEdit && field.defaultValue !== undefined) return field.defaultValue;
  if (field.fk || field.type === 'number' || field.type === 'decimal') return null;
  return '';
}

/** Opciones del select; si el registro trae un valor antiguo que no esta en la lista, se agrega para no perderlo. */
function optionsFor(field, value) {
  const options = field.options || [];
  const current = value === null || value === undefined ? '' : String(value).trim();
  if (current && !options.some((option) => option.value === current)) {
    return [...options, { value: current, label: `${current} (valor actual)` }];
  }
  return options;
}

const formFields = (entity) => entity.fields.filter((field) => field.name !== 'fotoUrl' && !field.listOnly);

export default function EntityForm({ entity, open, initial, onClose, onSubmit, submitting }) {
  const [form, setForm] = useState({});
  const [errors, setErrors] = useState({});
  const isEdit = Boolean(initial);

  useEffect(() => {
    if (!open) return;
    const next = {};
    formFields(entity).forEach((field) => {
      const value = initial?.[field.name];
      next[field.name] = value === undefined || value === null
        ? initialValue(field, Boolean(initial))
        : (field.options ? String(value).trim() : value);
    });
    if (entity.hasPhoto) next.fotoUrl = initial?.fotoUrl ?? '';
    setForm(next);
    setErrors({});
  }, [entity, initial, open]);

  const setValue = (name, value) => setForm((prev) => ({ ...prev, [name]: value }));

  const handleSubmit = (event) => {
    event.preventDefault();
    const nextErrors = {};
    formFields(entity).forEach((field) => {
      const value = form[field.name];
      const empty = value === null || value === undefined || String(value).trim() === '';
      if (field.required && !field.readOnly && empty) nextErrors[field.name] = 'Campo obligatorio';
      else if (!empty && field.pattern && !new RegExp(field.pattern).test(String(value).trim())) {
        nextErrors[field.name] = field.patternMessage || 'Formato no válido';
      }
      if (!empty && (field.type === 'number' || field.type === 'decimal') && Number(value) < 0) {
        nextErrors[field.name] = 'No puede ser negativo';
      }
    });
    if (Object.keys(nextErrors).length) {
      setErrors(nextErrors);
      return;
    }
    const payload = { ...form };
    formFields(entity).forEach((field) => {
      const value = payload[field.name];
      if ((field.type === 'number' || field.type === 'decimal' || field.fk) && value !== null && value !== '') {
        payload[field.name] = Number(value);
      } else if (value === '') {
        payload[field.name] = null;
      } else if (typeof value === 'string') {
        payload[field.name] = value.trim();
      }
    });
    onSubmit(payload);
  };

  const visibleFields = formFields(entity);

  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="md" TransitionComponent={Zoom} sx={{ '& .MuiDialog-paper': { borderRadius: 3 } }}>
      <form onSubmit={handleSubmit}>
        <DialogTitle sx={{ pb: 1 }}>{isEdit ? `Editar ${entity.label}` : `Nuevo registro de ${entity.label}`}</DialogTitle>
        <DialogContent dividers>
          {entity.note && !isEdit && <Alert severity="info" sx={{ mb: 2 }}>{entity.note}</Alert>}
          {entity.hasPhoto && (
            <ImageUpload
              label={`Foto de ${entity.label.toLowerCase()}`}
              value={form.fotoUrl}
              onChange={(url) => setValue('fotoUrl', url)}
              circular={['persona', 'empresa', 'usuario'].includes(entity.key)}
            />
          )}
          <Grid container spacing={2} sx={{ mt: entity.hasPhoto ? 2 : 0.5 }}>
            {visibleFields.map((field) => (
              <Grid item xs={12} sm={6} md={4} key={field.name}>
                {field.fk ? (
                  <FkSelect
                    field={field}
                    value={form[field.name]}
                    onChange={(value) => setValue(field.name, value)}
                    error={errors[field.name]}
                  />
                ) : (
                  <TextField
                    fullWidth
                    size="small"
                    select={Boolean(field.options)}
                    label={field.label}
                    type={field.options ? undefined : field.type === 'number' || field.type === 'decimal'
                      ? 'number'
                      : field.type === 'date' ? 'date' : field.type === 'datetime' ? 'datetime-local' : 'text'}
                    value={form[field.name] ?? ''}
                    onChange={(event) => setValue(field.name, event.target.value)}
                    error={Boolean(errors[field.name])}
                    helperText={errors[field.name] || field.helper || ''}
                    disabled={Boolean(field.readOnly)}
                    InputLabelProps={field.type === 'date' || field.type === 'datetime' || field.readOnly ? { shrink: true } : undefined}
                    inputProps={field.type === 'decimal' ? { step: '0.01', min: 0 } : field.type === 'number' ? { min: 0 } : undefined}
                    required={field.required && !field.readOnly}
                  >
                    {field.options && optionsFor(field, form[field.name]).map((option) => (
                      <MenuItem key={option.value} value={option.value}>{option.label}</MenuItem>
                    ))}
                  </TextField>
                )}
              </Grid>
            ))}
          </Grid>
        </DialogContent>
        <DialogActions>
          <Button onClick={onClose} disabled={submitting}>Cancelar</Button>
          <Button type="submit" variant="contained" disabled={submitting}>
            {submitting ? 'Guardando...' : 'Guardar'}
          </Button>
        </DialogActions>
      </form>
    </Dialog>
  );
}
