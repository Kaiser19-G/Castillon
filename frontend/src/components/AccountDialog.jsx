import React, { useState } from 'react';
import {
  Alert, Avatar, Box, Button, Chip, Dialog, DialogContent, DialogTitle, Divider,
  TextField, Typography, Zoom
} from '@mui/material';
import LockResetIcon from '@mui/icons-material/LockReset';
import { useAuth } from '../auth/AuthContext';

export default function AccountDialog({ open, onClose }) {
  const { user, isAdmin, changePassword } = useAuth();
  const [actual, setActual] = useState('');
  const [nueva, setNueva] = useState('');
  const [confirmar, setConfirmar] = useState('');
  const [busy, setBusy] = useState(false);
  const [message, setMessage] = useState(null);

  const handleSubmit = async (event) => {
    event.preventDefault();
    setMessage(null);
    if (nueva !== confirmar) {
      setMessage({ severity: 'error', text: 'La nueva clave y la confirmación no coinciden' });
      return;
    }
    setBusy(true);
    try {
      await changePassword({ actual, nueva });
      setMessage({ severity: 'success', text: 'Clave actualizada correctamente' });
      setActual('');
      setNueva('');
      setConfirmar('');
    } catch (err) {
      setMessage({ severity: 'error', text: err.message });
    } finally {
      setBusy(false);
    }
  };

  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="xs" TransitionComponent={Zoom}>
      <form onSubmit={handleSubmit}>
        <DialogTitle sx={{ pb: 1 }}>Mi cuenta</DialogTitle>
        <DialogContent dividers>
          <Box sx={{ display: 'flex', alignItems: 'center', gap: 2, mb: 2 }}>
            <Avatar src={user?.fotoUrl || undefined} sx={{ width: 56, height: 56, bgcolor: '#123a5e' }}>
              {user?.logeo?.charAt(0).toUpperCase()}
            </Avatar>
            <Box sx={{ minWidth: 0 }}>
              <Typography fontWeight={700} noWrap>{user?.logeo}</Typography>
              <Typography variant="caption" color="text.secondary">{user?.tipoUsuario}</Typography>
            </Box>
            <Chip size="small" color={isAdmin ? 'secondary' : 'primary'} label={isAdmin ? 'Admin' : 'Usuario'} sx={{ ml: 'auto' }} />
          </Box>
          <Divider sx={{ mb: 2.5 }} />
          <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mb: 1 }}>
            <LockResetIcon fontSize="small" color="primary" />
            <Typography variant="subtitle2">Cambiar contraseña</Typography>
          </Box>
          {message && <Alert severity={message.severity} sx={{ mb: 2 }}>{message.text}</Alert>}
          <TextField fullWidth size="small" margin="normal" type="password" label="Contraseña actual"
            value={actual} onChange={(event) => setActual(event.target.value)} autoComplete="current-password" />
          <TextField fullWidth size="small" margin="normal" type="password" label="Nueva contraseña"
            value={nueva} onChange={(event) => setNueva(event.target.value)} autoComplete="new-password" inputProps={{ minLength: 6 }} />
          <TextField fullWidth size="small" margin="normal" type="password" label="Confirmar nueva contraseña"
            value={confirmar} onChange={(event) => setConfirmar(event.target.value)} autoComplete="new-password" inputProps={{ minLength: 6 }} />
          <Button type="submit" fullWidth variant="contained" disabled={busy} sx={{ mt: 2 }}>
            {busy ? 'Guardando...' : 'Actualizar contraseña'}
          </Button>
        </DialogContent>
      </form>
    </Dialog>
  );
}
