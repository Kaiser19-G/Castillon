import React, { useEffect, useState } from 'react';
import {
  Button, Dialog, DialogActions, DialogContent, DialogTitle, Grid, TextField, Zoom
} from '@mui/material';
import FkSelect from './FkSelect';
import ImageUpload from './ImageUpload';

function initialValue(field) {
  if (field.fk || field.type === 'number' || field.type === 'decimal') return null;
  return '';
}

export default function EntityForm({ entity, open, initial, onClose, onSubmit, submitting }) {
  const [form, setForm] = useState({});
  const [errors, setErrors] = useState({});
  const isEdit = Boolean(initial);

  useEffect(() => {
    if (!open) return;
    const next = {};
    entity.fields.forEach((field) => {
      const value = initial?.[field.name];
      next[field.name] = value === undefined || value === null ? initialValue(field) : value;
    });
    setForm(next);
    setErrors({});
  }, [entity, initial, open]);

  const setValue = (name, value) => setForm((prev) => ({ ...prev, [name]: value }));

  const handleSubmit = (event) => {
    event.preventDefault();
    const nextErrors = {};
    entity.fields.filter((field) => field.required && (form[field.name] === null || form[field.name] === ''))
      .forEach((field) => { nextErrors[field.name] = 'Campo obligatorio'; });
    if (Object.keys(nextErrors).length) {
      setErrors(nextErrors);
      return;
    }
    const payload = { ...form };
    entity.fields.forEach((field) => {
      const value = payload[field.name];
      if ((field.type === 'number' || field.type === 'decimal' || field.fk) && value !== null && value !== '') {
        payload[field.name] = Number(value);
      } else if (value === '') {
        payload[field.name] = null;
      }
    });
    onSubmit(payload);
  };

  const visibleFields = entity.fields.filter((field) => field.name !== 'fotoUrl');

  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="md" TransitionComponent={Zoom} sx={{ '& .MuiDialog-paper': { borderRadius: 3 } }}>
      <form onSubmit={handleSubmit}>
        <DialogTitle sx={{ pb: 1 }}>{isEdit ? `Editar ${entity.label}` : `Nuevo registro de ${entity.label}`}</DialogTitle>
        <DialogContent dividers>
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
                    label={field.label}
                    type={field.type === 'number' || field.type === 'decimal'
                      ? 'number'
                      : field.type === 'date' ? 'date' : field.type === 'datetime' ? 'datetime-local' : 'text'}
                    value={form[field.name] ?? ''}
                    onChange={(event) => setValue(field.name, event.target.value)}
                    error={Boolean(errors[field.name])}
                    helperText={errors[field.name] || ''}
                    inputProps={field.type === 'decimal' ? { step: '0.01' } : undefined}
                    required={field.required}
                  />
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
