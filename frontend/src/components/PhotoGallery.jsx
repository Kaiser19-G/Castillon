import React, { useMemo, useState } from 'react';
import {
  Avatar, Box, Card, CardActions, CardContent, Dialog, Grid, IconButton,
  InputAdornment, Paper, TextField, Tooltip, Typography, Zoom
} from '@mui/material';
import EditIcon from '@mui/icons-material/Edit';
import DeleteIcon from '@mui/icons-material/Delete';
import ImageOutlinedIcon from '@mui/icons-material/ImageOutlined';
import SearchOutlinedIcon from '@mui/icons-material/SearchOutlined';
import CloseIcon from '@mui/icons-material/Close';

function initials(row, entity) {
  const text = String(row?.[entity.labelField] ?? '');
  return text.split(/\s+/).slice(0, 2).map((word) => word.charAt(0)).join('').toUpperCase() || '#';
}

export default function PhotoGallery({ entity, rows, onEdit, onDelete, canEdit = true }) {
  const [query, setQuery] = useState('');
  const [preview, setPreview] = useState(null);

  const filtered = useMemo(() => {
    const term = query.trim().toLowerCase();
    if (!term) return rows;
    return rows.filter((row) => String(row[entity.labelField] ?? '').toLowerCase().includes(term)
      || String(row[entity.idField]).includes(term));
  }, [rows, query, entity]);

  if (!rows.length) {
    return (
      <Paper sx={{ p: 5, textAlign: 'center' }}>
        <ImageOutlinedIcon sx={{ fontSize: 48, color: '#b7c7d8' }} />
        <Typography color="text.secondary" sx={{ mt: 1 }}>No hay registros para mostrar.</Typography>
      </Paper>
    );
  }

  return (
    <Box>
      <Box sx={{ display: 'flex', alignItems: 'center', gap: 1.5, mb: 2, flexWrap: 'wrap' }}>
        <TextField
          size="small"
          placeholder={`Buscar en ${entity.label}...`}
          value={query}
          onChange={(event) => setQuery(event.target.value)}
          InputProps={{ startAdornment: <InputAdornment position="start"><SearchOutlinedIcon fontSize="small" /></InputAdornment> }}
          sx={{ width: { xs: '100%', sm: 300 } }}
        />
        <Typography variant="body2" color="text.secondary">{filtered.length} resultado(s)</Typography>
      </Box>
      <Grid container spacing={2.5}>
        {filtered.map((row) => (
          <Grid item xs={12} sm={6} md={4} lg={3} key={row[entity.idField]}>
            <Card className="slide-up" sx={{ height: '100%', display: 'flex', flexDirection: 'column', overflow: 'hidden', transition: 'transform .18s, box-shadow .18s', '&:hover': { transform: 'translateY(-4px)', boxShadow: '0 16px 36px rgba(15,44,76,.18)' } }}>
              <Box
                onClick={() => row.fotoUrl && setPreview(row)}
                sx={{ height: 168, bgcolor: '#e9f0f7', display: 'flex', alignItems: 'center', justifyContent: 'center', overflow: 'hidden', cursor: row.fotoUrl ? 'zoom-in' : 'default' }}
              >
                {row.fotoUrl ? (
                  <Box component="img" src={row.fotoUrl} alt={String(row[entity.labelField] ?? '')} sx={{ width: '100%', height: '100%', objectFit: 'cover', transition: 'transform .3s', '&:hover': { transform: 'scale(1.05)' } }} />
                ) : (
                  <Avatar sx={{ width: 72, height: 72, bgcolor: '#d5e3f0', color: '#123a5e', fontSize: 26 }}>
                    {initials(row, entity)}
                  </Avatar>
                )}
              </Box>
              <CardContent sx={{ flexGrow: 1 }}>
                <Typography variant="subtitle1" noWrap fontWeight={700}>
                  {String(row[entity.labelField] ?? `Registro #${row[entity.idField]}`)}
                </Typography>
                <Typography variant="caption" color="text.secondary">Código #{row[entity.idField]}</Typography>
                {row.marca && <Typography variant="body2" color="text.secondary" sx={{ mt: .5 }}>{row.marca}</Typography>}
                {row.precio !== undefined && (
                  <Typography variant="body2" color="secondary.dark" fontWeight={700} sx={{ mt: .5 }}>
                    S/ {Number(row.precio || 0).toFixed(2)}
                  </Typography>
                )}
              </CardContent>
              <CardActions sx={{ justifyContent: 'flex-end', pt: 0 }}>
                {canEdit ? (
                  <>
                    <Tooltip title="Editar"><IconButton size="small" onClick={() => onEdit(row)}><EditIcon fontSize="small" /></IconButton></Tooltip>
                    <Tooltip title="Eliminar"><IconButton size="small" color="error" onClick={() => onDelete(row)}><DeleteIcon fontSize="small" /></IconButton></Tooltip>
                  </>
                ) : (
                  <Typography variant="caption" color="text.secondary">Solo lectura</Typography>
                )}
              </CardActions>
            </Card>
          </Grid>
        ))}
      </Grid>

      <Dialog open={Boolean(preview)} onClose={() => setPreview(null)} maxWidth="md" fullWidth TransitionComponent={Zoom}>
        <Box sx={{ position: 'relative', bgcolor: '#0b243c', p: 2 }}>
          <IconButton onClick={() => setPreview(null)} sx={{ position: 'absolute', top: 8, right: 8, color: '#fff' }}>
            <CloseIcon />
          </IconButton>
          {preview?.fotoUrl && (
            <Box component="img" src={preview.fotoUrl} alt="Vista previa" sx={{ width: '100%', maxHeight: '75vh', objectFit: 'contain', borderRadius: 2 }} />
          )}
          <Typography align="center" color="#fff" sx={{ mt: 1.5, fontWeight: 700 }}>
            {String(preview?.[entity.labelField] ?? '')}
          </Typography>
        </Box>
      </Dialog>
    </Box>
  );
}
