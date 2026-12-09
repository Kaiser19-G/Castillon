import React, { useState } from 'react';
import { Navigate, useLocation, useNavigate } from 'react-router-dom';
import {
  Alert, Box, Button, Divider, IconButton, InputAdornment, Paper, TextField,
  Tooltip, Typography
} from '@mui/material';
import VisibilityIcon from '@mui/icons-material/Visibility';
import VisibilityOffIcon from '@mui/icons-material/VisibilityOff';
import ArrowForwardIcon from '@mui/icons-material/ArrowForward';
import LockOutlinedIcon from '@mui/icons-material/LockOutlined';
import PersonOutlineIcon from '@mui/icons-material/PersonOutline';
import VerifiedIcon from '@mui/icons-material/Verified';
import BoltIcon from '@mui/icons-material/Bolt';
import { useAuth } from '../auth/AuthContext';

export default function Login() {
  const { user, login } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();
  const [logeo, setLogeo] = useState('');
  const [clave, setClave] = useState('');
  const [show, setShow] = useState(false);
  const [busy, setBusy] = useState(false);
  const [error, setError] = useState('');

  if (user) return <Navigate to="/" replace />;

  const handleSubmit = async (event) => {
    event.preventDefault();
    setBusy(true);
    setError('');
    try {
      await login(logeo.trim(), clave);
      navigate(location.state?.from?.pathname || '/', { replace: true });
    } catch (err) {
      setError(err.message);
    } finally {
      setBusy(false);
    }
  };

  return (
    <Box className="fade-in" sx={{ minHeight: '100vh', display: 'grid', gridTemplateColumns: { xs: '1fr', md: '1.05fr .95fr' } }}>
      <Box sx={{
        display: { xs: 'none', md: 'flex' }, flexDirection: 'column', justifyContent: 'space-between',
        p: 6, color: '#fff', position: 'relative', overflow: 'hidden',
        background: 'linear-gradient(145deg, #0b243c 0%, #123a5e 55%, #1d5b8a 100%)'
      }}>
        <Box sx={{ position: 'absolute', width: 420, height: 420, borderRadius: '50%', bgcolor: 'rgba(240,138,60,.18)', top: -150, right: -120 }} />
        <Box sx={{ position: 'absolute', width: 280, height: 280, borderRadius: '50%', border: '1px solid rgba(255,255,255,.12)', bottom: -90, left: -70 }} />
        <Box sx={{ position: 'relative' }}>
          <Box component="img" src="/logo.svg" alt="Logo" sx={{ width: 54, height: 54 }} />
          <Typography variant="h4" sx={{ mt: 3, fontWeight: 800 }}>CASTILLON V2</Typography>
          <Typography sx={{ color: 'rgba(255,255,255,.72)', mt: 1, maxWidth: 420 }}>
            Suite comercial y administrativa para gestionar maestros, operaciones y reportes en un solo lugar.
          </Typography>
        </Box>
        <Box sx={{ position: 'relative', display: 'grid', gap: 2, maxWidth: 430 }}>
          {[
            { icon: <VerifiedIcon />, text: 'Control por roles: administrador, cajero, gerente y más' },
            { icon: <BoltIcon />, text: 'CRUD completo de 25 tablas con validación en tiempo real' },
            { icon: <LockOutlinedIcon />, text: 'Acceso seguro con JWT y claves cifradas' }
          ].map((item) => (
            <Box key={item.text} sx={{ display: 'flex', alignItems: 'center', gap: 1.5 }}>
              <Box sx={{ width: 38, height: 38, borderRadius: 2, display: 'grid', placeItems: 'center', bgcolor: 'rgba(240,138,60,.22)', color: '#ffb27a' }}>
                {item.icon}
              </Box>
              <Typography variant="body2" sx={{ color: 'rgba(255,255,255,.85)' }}>{item.text}</Typography>
            </Box>
          ))}
        </Box>
        <Typography variant="caption" sx={{ color: 'rgba(255,255,255,.45)', position: 'relative' }}>
          © 2026 Castillon · Panel administrativo
        </Typography>
      </Box>

      <Box sx={{ display: 'grid', placeItems: 'center', p: { xs: 2, sm: 4 }, bgcolor: '#f4f7fb' }}>
        <Paper elevation={0} className="slide-up" sx={{ width: '100%', maxWidth: 430, p: { xs: 3, sm: 4 }, borderRadius: 3, border: '1px solid #e5edf5' }}>
          <Box component="img" src="/logo.svg" alt="Logo" sx={{ width: 46, height: 46, display: { xs: 'block', md: 'none' }, mb: 2 }} />
          <Typography variant="overline" color="secondary" sx={{ fontWeight: 800, letterSpacing: '.14em' }}>Acceso al sistema</Typography>
          <Typography variant="h4" sx={{ mt: .3, mb: .5 }}>Bienvenido</Typography>
          <Typography variant="body2" color="text.secondary" sx={{ mb: 3 }}>
            Ingresa tus credenciales para continuar
          </Typography>

          {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}

          <form onSubmit={handleSubmit}>
            <TextField
              fullWidth label="Usuario o correo" margin="normal" autoFocus autoComplete="username"
              value={logeo} onChange={(event) => setLogeo(event.target.value)}
              InputProps={{ startAdornment: <InputAdornment position="start"><PersonOutlineIcon fontSize="small" /></InputAdornment> }}
            />
            <TextField
              fullWidth label="Contraseña" margin="normal" autoComplete="current-password"
              type={show ? 'text' : 'password'} value={clave}
              onChange={(event) => setClave(event.target.value)}
              InputProps={{
                startAdornment: <InputAdornment position="start"><LockOutlinedIcon fontSize="small" /></InputAdornment>,
                endAdornment: (
                  <InputAdornment position="end">
                    <Tooltip title={show ? 'Ocultar' : 'Mostrar'}>
                      <IconButton onClick={() => setShow((prev) => !prev)} edge="end">
                        {show ? <VisibilityOffIcon fontSize="small" /> : <VisibilityIcon fontSize="small" />}
                      </IconButton>
                    </Tooltip>
                  </InputAdornment>
                )
              }}
            />
            <Button type="submit" fullWidth variant="contained" size="large" disabled={busy} endIcon={<ArrowForwardIcon />} sx={{ mt: 2.5, py: 1.2 }}>
              {busy ? 'Ingresando...' : 'Ingresar'}
            </Button>
          </form>

          <Divider sx={{ my: 3 }} />
          <Typography variant="caption" color="text.secondary" align="center" display="block">
            Acceso inicial: <strong>admin</strong> / <strong>123456</strong>. Cámbialo desde “Mi cuenta”.
          </Typography>
        </Paper>
      </Box>
    </Box>
  );
}
