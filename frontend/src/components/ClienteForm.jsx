import React, { useEffect, useState } from 'react';
import {
  Alert, Box, Button, CircularProgress, Dialog, DialogActions, DialogContent, DialogTitle,
  Grid, MenuItem, TextField, ToggleButton, ToggleButtonGroup, Typography, Zoom
} from '@mui/material';
import PersonIcon from '@mui/icons-material/Person';
import BusinessIcon from '@mui/icons-material/Business';
import api from '../api/client';
import { entityByKey } from '../api/registry';
import FkSelect from './FkSelect';

/*
 * Formulario de Cliente.
 * En CASTILLONV2 la tabla CLIENTE solo guarda IDPERSONA o IDEMPRESA, asi que
 * "Nuevo cliente" pide los datos de la persona o de la empresa. El backend
 * inserta la PERSONA/EMPRESA y el trigger de la BD crea el CLIENTE.
 */

const PERSONA_VACIA = {
  idDistrito: null, nombres: '', apepaterno: '', apematerno: '', estCivil: '', dni: '',
  direccion: '', celular: '', fecnac: '', correo: '', estado: '1'
};
const EMPRESA_VACIA = { ruc: '', razonSocial: '', direccion: '', telefono: '', estado: '1' };

const ESTADOS = [{ value: '1', label: 'Activo' }, { value: '0', label: 'Inactivo' }];
// Codigos que usa CASTILLONV2 en PERSONA.EST_CIVIL
const ESTADOS_CIVILES = [
  { value: 'SO', label: 'Soltero(a)' }, { value: 'CA', label: 'Casado(a)' },
  { value: 'VI', label: 'Viudo(a)' }, { value: 'DI', label: 'Divorciado(a)' }
];

const REGLAS_PERSONA = [
  ['nombres', 'Los nombres son obligatorios', (v) => v.trim() !== ''],
  ['apepaterno', 'El apellido paterno es obligatorio', (v) => v.trim() !== ''],
  ['dni', 'El DNI tiene 8 dígitos', (v) => /^\d{8}$/.test(v.trim())],
  ['celular', 'El celular tiene 9 dígitos', (v) => v.trim() === '' || /^\d{9}$/.test(v.trim())],
  ['correo', 'Correo no válido', (v) => v.trim() === '' || /^[^@\s]+@[^@\s]+\.[^@\s]+$/.test(v.trim())]
];
const REGLAS_EMPRESA = [
  ['ruc', 'El RUC tiene 11 dígitos', (v) => /^\d{11}$/.test(v.trim())],
  ['razonSocial', 'La razón social es obligatoria', (v) => v.trim() !== '']
];

const limpiar = (obj) => Object.fromEntries(Object.entries(obj).map(([k, v]) => {
  if (typeof v === 'string') return [k, v.trim() === '' ? null : v.trim()];
  return [k, v ?? null];
}));

const sinNulos = (obj, base) => Object.fromEntries(Object.keys({ ...base, ...obj }).map((k) => [
  k, obj?.[k] === null || obj?.[k] === undefined ? base[k] ?? '' : (typeof obj[k] === 'string' ? obj[k].trim() : obj[k])
]));

export default function ClienteForm({ open, initial, onClose, onSaved }) {
  const isEdit = Boolean(initial);
  const [tipo, setTipo] = useState('PERSONA');
  const [persona, setPersona] = useState(PERSONA_VACIA);
  const [empresa, setEmpresa] = useState(EMPRESA_VACIA);
  const [estado, setEstado] = useState('1');
  const [errors, setErrors] = useState({});
  const [loading, setLoading] = useState(false);
  const [saving, setSaving] = useState(false);
  const [serverError, setServerError] = useState('');
  const [original, setOriginal] = useState({});

  useEffect(() => {
    if (!open) return;
    setErrors({});
    setServerError('');
    if (!isEdit) {
      setTipo('PERSONA');
      setPersona(PERSONA_VACIA);
      setEmpresa(EMPRESA_VACIA);
      setEstado('1');
      setOriginal({});
      return;
    }
    setLoading(true);
    api.get(`/cliente/${initial.idCliente}/completo`)
      .then((response) => {
        const data = response.data;
        setTipo(data.tipo || 'PERSONA');
        setPersona(data.persona ? sinNulos(data.persona, PERSONA_VACIA) : PERSONA_VACIA);
        setEmpresa(data.empresa ? sinNulos(data.empresa, EMPRESA_VACIA) : EMPRESA_VACIA);
        setEstado((data.estado || '1').trim());
        setOriginal(sinNulos(data.persona || data.empresa || {}, {}));
      })
      .catch((err) => setServerError(err.message))
      .finally(() => setLoading(false));
  }, [open, isEdit, initial]);

  const setP = (name) => (event) => setPersona((prev) => ({ ...prev, [name]: event.target.value }));
  const setE = (name) => (event) => setEmpresa((prev) => ({ ...prev, [name]: event.target.value }));

  const handleSubmit = async (event) => {
    event.preventDefault();
    const datos = tipo === 'PERSONA' ? persona : empresa;
    const reglas = tipo === 'PERSONA' ? REGLAS_PERSONA : REGLAS_EMPRESA;
    const nextErrors = {};
    reglas.forEach(([campo, mensaje, ok]) => {
      const valor = String(datos[campo] ?? '');
      // En edicion no se obliga a corregir el formato de datos antiguos que no cambiaron
      const sinCambio = isEdit && valor.trim() === String(original[campo] ?? '').trim() && valor.trim() !== '';
      if (!sinCambio && !ok(valor)) nextErrors[campo] = mensaje;
    });
    if (Object.keys(nextErrors).length) {
      setErrors(nextErrors);
      return;
    }
    const body = {
      tipo,
      estado,
      persona: tipo === 'PERSONA' ? limpiar(persona) : null,
      empresa: tipo === 'EMPRESA' ? limpiar(empresa) : null
    };
    setSaving(true);
    setServerError('');
    try {
      if (isEdit) await api.put(`/cliente/${initial.idCliente}/completo`, body);
      else await api.post('/cliente/completo', body);
      onSaved(isEdit ? 'Cliente actualizado' : 'Cliente registrado');
    } catch (err) {
      setServerError(err.message);
    } finally {
      setSaving(false);
    }
  };

  const tf = (label, value, onChange, campo, props = {}) => (
    <TextField
      fullWidth size="small" label={label} value={value ?? ''} onChange={onChange}
      error={Boolean(errors[campo])} helperText={errors[campo] || props.helperText || ''}
      {...props}
    />
  );

  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="md" TransitionComponent={Zoom} sx={{ '& .MuiDialog-paper': { borderRadius: 3 } }}>
      <form onSubmit={handleSubmit} noValidate>
        <DialogTitle sx={{ pb: 1 }}>
          {isEdit ? `Editar cliente #${initial.idCliente}` : 'Nuevo cliente'}
        </DialogTitle>
        <DialogContent dividers>
          {loading ? (
            <Box sx={{ display: 'flex', justifyContent: 'center', p: 4 }}><CircularProgress /></Box>
          ) : (
            <>
              {!isEdit && (
                <Alert severity="info" sx={{ mb: 2 }}>
                  Se registra la persona o la empresa y la base de datos crea el cliente automáticamente.
                </Alert>
              )}
              {serverError && <Alert severity="error" sx={{ mb: 2 }}>{serverError}</Alert>}

              <Box sx={{ display: 'flex', alignItems: 'center', gap: 2, mb: 2, flexWrap: 'wrap' }}>
                <ToggleButtonGroup
                  exclusive size="small" color="primary" value={tipo}
                  onChange={(_e, value) => { if (value && !isEdit) { setTipo(value); setErrors({}); } }}
                  disabled={isEdit}
                >
                  <ToggleButton value="PERSONA"><PersonIcon fontSize="small" sx={{ mr: 1 }} />Persona natural</ToggleButton>
                  <ToggleButton value="EMPRESA"><BusinessIcon fontSize="small" sx={{ mr: 1 }} />Empresa</ToggleButton>
                </ToggleButtonGroup>
                <TextField select size="small" label="Estado del cliente" value={estado}
                  onChange={(e) => setEstado(e.target.value)} sx={{ minWidth: 180 }}>
                  {ESTADOS.map((o) => <MenuItem key={o.value} value={o.value}>{o.label}</MenuItem>)}
                </TextField>
                {isEdit && <Typography variant="caption" color="text.secondary">El tipo no se puede cambiar al editar.</Typography>}
              </Box>

              {tipo === 'PERSONA' ? (
                <Grid container spacing={2}>
                  <Grid item xs={12} sm={6} md={4}>{tf('Nombres *', persona.nombres, setP('nombres'), 'nombres', { inputProps: { maxLength: 80 } })}</Grid>
                  <Grid item xs={12} sm={6} md={4}>{tf('Apellido paterno *', persona.apepaterno, setP('apepaterno'), 'apepaterno', { inputProps: { maxLength: 70 } })}</Grid>
                  <Grid item xs={12} sm={6} md={4}>{tf('Apellido materno', persona.apematerno, setP('apematerno'), 'apematerno', { inputProps: { maxLength: 70 } })}</Grid>
                  <Grid item xs={12} sm={6} md={4}>{tf('DNI *', persona.dni, setP('dni'), 'dni', { inputProps: { maxLength: 8, inputMode: 'numeric' } })}</Grid>
                  <Grid item xs={12} sm={6} md={4}>{tf('Celular', persona.celular, setP('celular'), 'celular', { inputProps: { maxLength: 9, inputMode: 'numeric' } })}</Grid>
                  <Grid item xs={12} sm={6} md={4}>{tf('Correo', persona.correo, setP('correo'), 'correo', { inputProps: { maxLength: 80 } })}</Grid>
                  <Grid item xs={12} sm={6} md={4}>{tf('Fecha de nacimiento', persona.fecnac, setP('fecnac'), 'fecnac', { type: 'date', InputLabelProps: { shrink: true } })}</Grid>
                  <Grid item xs={12} sm={6} md={4}>
                    <TextField select fullWidth size="small" label="Estado civil" value={persona.estCivil ?? ''} onChange={setP('estCivil')}>
                      <MenuItem value=""><em>Sin especificar</em></MenuItem>
                      {ESTADOS_CIVILES.map((o) => <MenuItem key={o.value} value={o.value}>{o.label}</MenuItem>)}
                    </TextField>
                  </Grid>
                  <Grid item xs={12} sm={6} md={4}>
                    <FkSelect
                      field={{ name: 'idDistrito', label: 'Distrito', fk: { key: 'distrito', labelField: entityByKey.distrito.labelField } }}
                      value={persona.idDistrito}
                      onChange={(v) => setPersona((prev) => ({ ...prev, idDistrito: v }))}
                    />
                  </Grid>
                  <Grid item xs={12}>{tf('Dirección', persona.direccion, setP('direccion'), 'direccion', { inputProps: { maxLength: 90 } })}</Grid>
                </Grid>
              ) : (
                <Grid container spacing={2}>
                  <Grid item xs={12} sm={6} md={4}>{tf('RUC *', empresa.ruc, setE('ruc'), 'ruc', { inputProps: { maxLength: 11, inputMode: 'numeric' } })}</Grid>
                  <Grid item xs={12} sm={6} md={8}>{tf('Razón social *', empresa.razonSocial, setE('razonSocial'), 'razonSocial', { inputProps: { maxLength: 90 } })}</Grid>
                  <Grid item xs={12} sm={6} md={4}>{tf('Teléfono', empresa.telefono, setE('telefono'), 'telefono', { inputProps: { maxLength: 10 } })}</Grid>
                  <Grid item xs={12} sm={6} md={8}>{tf('Dirección', empresa.direccion, setE('direccion'), 'direccion', { inputProps: { maxLength: 90 } })}</Grid>
                </Grid>
              )}
            </>
          )}
        </DialogContent>
        <DialogActions>
          <Button onClick={onClose} disabled={saving}>Cancelar</Button>
          <Button type="submit" variant="contained" disabled={saving || loading}>
            {saving ? 'Guardando...' : 'Guardar'}
          </Button>
        </DialogActions>
      </form>
    </Dialog>
  );
}
