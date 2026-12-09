import React, { useState } from 'react';
import { Avatar, Box, Button, CircularProgress, Typography } from '@mui/material';
import PhotoCameraIcon from '@mui/icons-material/PhotoCamera';
import DeleteOutlineIcon from '@mui/icons-material/DeleteOutline';
import api, { deleteImage } from '../api/client';

export default function ImageUpload({ value, onChange, label, circular = false }) {
  const [busy, setBusy] = useState(false);
  const [error, setError] = useState('');

  const handleFile = async (event) => {
    const file = event.target.files?.[0];
    if (!file) return;
    setBusy(true);
    setError('');
    try {
      const form = new FormData();
      form.append('archivo', file);
      const response = await api.post('/archivos', form, {
        headers: { 'Content-Type': 'multipart/form-data' }
      });
      onChange(response.data);
    } catch (err) {
      setError(err.message);
    } finally {
      setBusy(false);
      event.target.value = '';
    }
  };

  const handleRemove = async () => {
    if (value) {
      try { await deleteImage(value); } catch {}
    }
    onChange(null);
  };

  return (
    <Box sx={{ display: 'flex', alignItems: 'center', gap: 2, p: 1.5, border: '1px dashed #c7d4e1', borderRadius: 2, bgcolor: '#f9fbfd' }}>
      <Avatar
        src={value || undefined}
        variant={circular ? 'circular' : 'rounded'}
        sx={{ width: 72, height: 72, fontSize: 28, bgcolor: '#dce8f3', color: '#123a5e' }}
      >
        <PhotoCameraIcon />
      </Avatar>
      <Box sx={{ minWidth: 0 }}>
        <Typography variant="subtitle2" gutterBottom>{label || 'Foto'}</Typography>
        <Box sx={{ display: 'flex', gap: 1, alignItems: 'center', flexWrap: 'wrap' }}>
          <Button component="label" size="small" variant="outlined" startIcon={busy ? <CircularProgress size={14} /> : <PhotoCameraIcon />} disabled={busy}>
            {busy ? 'Subiendo...' : 'Seleccionar'}
            <input hidden type="file" accept="image/png,image/jpeg,image/gif,image/webp" onChange={handleFile} />
          </Button>
          {value && (
            <Button size="small" color="error" startIcon={<DeleteOutlineIcon />} onClick={handleRemove}>
              Quitar
            </Button>
          )}
        </Box>
        <Typography variant="caption" color={error ? 'error' : 'text.secondary'}>
          {error || 'JPG, PNG, GIF o WEBP · máx. 5 MB'}
        </Typography>
      </Box>
    </Box>
  );
}
