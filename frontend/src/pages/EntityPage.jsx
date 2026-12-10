import React, { useCallback, useEffect, useState } from 'react';
import { Link as RouterLink, useParams } from 'react-router-dom';
import {
  Alert, Box, Breadcrumbs, Button, ButtonGroup, Chip, Dialog, DialogActions,
  DialogContent, DialogContentText, DialogTitle, Link, Skeleton, Snackbar,
  Typography, Zoom
} from '@mui/material';
import HomeIcon from '@mui/icons-material/Home';
import AddIcon from '@mui/icons-material/Add';
import RefreshIcon from '@mui/icons-material/Refresh';
import ViewListIcon from '@mui/icons-material/ViewList';
import ViewModuleIcon from '@mui/icons-material/ViewModule';
import DataTable from '../components/DataTable';
import EntityForm from '../components/EntityForm';
import ClienteForm from '../components/ClienteForm';
import PhotoGallery from '../components/PhotoGallery';
import { useAuth } from '../auth/AuthContext';
import api, { createEntity, deleteEntity, listEntities, updateEntity } from '../api/client';
import { entityByKey } from '../api/registry';
import NotFound from './NotFound';

export default function EntityPage() {
  const { entityKey } = useParams();
  const entity = entityByKey[entityKey];
  const { canWrite } = useAuth();
  const [rows, setRows] = useState([]);
  const [optionLabels, setOptionLabels] = useState({});
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [formOpen, setFormOpen] = useState(false);
  const [editing, setEditing] = useState(null);
  const [toDelete, setToDelete] = useState(null);
  const [submitting, setSubmitting] = useState(false);
  const [view, setView] = useState('tabla');
  const [toast, setToast] = useState({ open: false, message: '', severity: 'success' });

  const loadRows = useCallback(() => {
    if (!entity) return;
    setLoading(true);
    listEntities(entity.key)
      .then((response) => {
        setRows(response.data || []);
        setError('');
      })
      .catch((err) => setError(err.message))
      .finally(() => setLoading(false));
  }, [entity]);

  useEffect(() => { loadRows(); }, [loadRows]);

  useEffect(() => {
    setView(entity?.hasPhoto ? 'galeria' : 'tabla');
  }, [entityKey]);

  useEffect(() => {
    if (!entity) return;
    const fkFields = entity.fields.filter((field) => field.fk);
    if (!fkFields.length) return;
    const keys = [...new Set(fkFields.map((field) => field.fk.key))];
    Promise.all(keys.map((key) => api.get(`/${key}`).catch(() => ({ data: [] }))))
      .then((responses) => {
        const labels = {};
        keys.forEach((key) => {
          const ref = entityByKey[key];
          const map = Object.fromEntries((responses[keys.indexOf(key)].data || []).map((row) => [
            row[ref.idField], row[ref.labelField] ?? row[ref.idField]
          ]));
          fkFields.filter((field) => field.fk.key === key).forEach((field) => { labels[field.name] = map; });
        });
        setOptionLabels(labels);
      });
  }, [entity]);

  if (!entity) return <NotFound />;

  const canEdit = canWrite(entity.key);
  const openCreate = () => { setEditing(null); setFormOpen(true); };
  const openEdit = (row) => { setEditing(row); setFormOpen(true); };

  const handleSubmit = async (payload) => {
    setSubmitting(true);
    try {
      if (editing) {
        await updateEntity(entity.key, editing[entity.idField], payload);
        setToast({ open: true, message: 'Registro actualizado', severity: 'success' });
      } else {
        await createEntity(entity.key, payload);
        setToast({ open: true, message: 'Registro creado', severity: 'success' });
      }
      setFormOpen(false);
      loadRows();
    } catch (err) {
      setToast({ open: true, message: err.message, severity: 'error' });
    } finally {
      setSubmitting(false);
    }
  };

  const handleDelete = async () => {
    try {
      await deleteEntity(entity.key, toDelete[entity.idField]);
      setToast({ open: true, message: 'Registro eliminado', severity: 'success' });
      loadRows();
    } catch (err) {
      setToast({ open: true, message: err.message, severity: 'error' });
    } finally {
      setToDelete(null);
    }
  };

  return (
    <Box className="fade-in">
      <Breadcrumbs separator="›" sx={{ mb: 1.5 }}>
        <Link component={RouterLink} to="/" underline="hover" color="inherit" sx={{ display: 'flex', alignItems: 'center', gap: .5, fontSize: 13 }}>
          <HomeIcon fontSize="small" /> Panel
        </Link>
        <Typography color="text.primary" sx={{ fontSize: 13 }}>{entity.label}</Typography>
      </Breadcrumbs>

      <Box sx={{ display: 'flex', alignItems: 'center', gap: 1.5, mb: 1, flexWrap: 'wrap' }}>
        <Typography variant="h4">{entity.label}</Typography>
        <Chip size="small" label={entity.group} color="secondary" variant="outlined" />
        {!canEdit && <Chip size="small" color="info" variant="outlined" label="Solo lectura" />}
        <Typography variant="body2" color="text.secondary">Tabla: {entity.table}</Typography>
        <Box sx={{ ml: 'auto', display: 'flex', gap: 1, flexWrap: 'wrap' }}>
          {entity.hasPhoto && (
            <ButtonGroup size="small" sx={{ mr: 0.5 }}>
              <Button startIcon={<ViewListIcon />} variant={view === 'tabla' ? 'contained' : 'outlined'} onClick={() => setView('tabla')}>
                Tabla
              </Button>
              <Button startIcon={<ViewModuleIcon />} variant={view === 'galeria' ? 'contained' : 'outlined'} onClick={() => setView('galeria')}>
                Galería
              </Button>
            </ButtonGroup>
          )}
          <Button startIcon={<RefreshIcon />} onClick={loadRows} disabled={loading}>Actualizar</Button>
          {canEdit && <Button variant="contained" startIcon={<AddIcon />} onClick={openCreate}>Nuevo</Button>}
        </Box>
      </Box>
      <Typography color="text.secondary" sx={{ mb: entity.note ? 1.5 : 3 }}>
        {rows.length} registro(s) · {canEdit ? 'CRUD completo' : 'Consulta'} {entity.hasPhoto ? '· imágenes incluidas' : ''}
      </Typography>
      {entity.note && <Alert severity="info" variant="outlined" sx={{ mb: 3 }}>{entity.note}</Alert>}
      {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}

      {loading ? (
        <PaperPlaceholder />
      ) : view === 'galeria' && entity.hasPhoto ? (
        <PhotoGallery entity={entity} rows={rows} onEdit={openEdit} onDelete={setToDelete} canEdit={canEdit} />
      ) : (
        <DataTable
          entity={entity}
          rows={rows}
          optionLabels={optionLabels}
          onEdit={openEdit}
          onDelete={setToDelete}
          canEdit={canEdit}
        />
      )}

      {canEdit && entity.customForm === 'cliente' && (
        <ClienteForm
          open={formOpen}
          initial={editing}
          onClose={() => setFormOpen(false)}
          onSaved={(message) => {
            setFormOpen(false);
            setToast({ open: true, message, severity: 'success' });
            loadRows();
          }}
        />
      )}
      {canEdit && !entity.customForm && (
        <EntityForm
          entity={entity}
          open={formOpen}
          initial={editing}
          submitting={submitting}
          onClose={() => setFormOpen(false)}
          onSubmit={handleSubmit}
        />
      )}
      <Dialog open={Boolean(toDelete)} onClose={() => setToDelete(null)} TransitionComponent={Zoom}>
        <DialogTitle>Confirmar eliminación</DialogTitle>
        <DialogContent>
          <DialogContentText>
            ¿Eliminar el registro #{toDelete?.[entity.idField]} de {entity.label}? Esta acción no se puede deshacer.
          </DialogContentText>
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setToDelete(null)}>Cancelar</Button>
          <Button color="error" variant="contained" onClick={handleDelete}>Eliminar</Button>
        </DialogActions>
      </Dialog>
      <Snackbar open={toast.open} autoHideDuration={4000} onClose={() => setToast((prev) => ({ ...prev, open: false }))}>
        <Alert severity={toast.severity} variant="filled">{toast.message}</Alert>
      </Snackbar>
    </Box>
  );
}

function PaperPlaceholder() {
  return (
    <Box sx={{ border: '1px solid #e8eef4', borderRadius: 2, bgcolor: '#fff', p: 2 }}>
      <Skeleton variant="rounded" height={40} sx={{ mb: 2 }} />
      {[0, 1, 2, 3, 4].map((item) => (
        <Skeleton key={item} variant="rounded" height={34} sx={{ mb: 1 }} />
      ))}
    </Box>
  );
}
