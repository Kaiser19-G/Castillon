import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import {
  Alert, Avatar, Box, Button, Card, CardActionArea, CardContent, Chip, CircularProgress,
  Divider, Grid, LinearProgress, Paper, Typography
} from '@mui/material';
import ShoppingCartIcon from '@mui/icons-material/ShoppingCart';
import PeopleIcon from '@mui/icons-material/People';
import Inventory2Icon from '@mui/icons-material/Inventory2';
import ReceiptLongIcon from '@mui/icons-material/ReceiptLong';
import BadgeIcon from '@mui/icons-material/Badge';
import AccountBalanceWalletIcon from '@mui/icons-material/AccountBalanceWallet';
import ArrowForwardIcon from '@mui/icons-material/ArrowForward';
import BoltIcon from '@mui/icons-material/Bolt';
import { getDashboard } from '../api/client';
import { entityByKey } from '../api/registry';

const cards = [
  { key: 'ventas', statKey: 'ventas', label: 'Ventas registradas', icon: ShoppingCartIcon, color: '#123a5e' },
  { key: 'cliente', statKey: 'clientes', label: 'Clientes', icon: PeopleIcon, color: '#1f9d76' },
  { key: 'producto', statKey: 'productos', label: 'Productos', icon: Inventory2Icon, color: '#f08a3c' },
  { key: 'pedidos', statKey: 'pedidos', label: 'Pedidos', icon: ReceiptLongIcon, color: '#5b4b9e' },
  { key: 'empleado', statKey: 'empleados', label: 'Empleados', icon: BadgeIcon, color: '#b03a5b' }
];

export default function Dashboard() {
  const [stats, setStats] = useState({});
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    let active = true;
    getDashboard()
      .then((response) => { if (active) { setStats(response.data || {}); setError(''); } })
      .catch((err) => { if (active) setError(err.message); })
      .finally(() => { if (active) setLoading(false); });
    return () => { active = false; };
  }, []);

  const money = (value) => Number(value || 0).toLocaleString('es-PE', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  const today = new Intl.DateTimeFormat('es-PE', { dateStyle: 'full' }).format(new Date());

  return (
    <Box>
      <Box sx={{
        position: 'relative', overflow: 'hidden', borderRadius: 3, p: { xs: 3, md: 4 }, mb: 3, color: '#fff',
        background: 'linear-gradient(115deg, #0b243c 0%, #123a5e 58%, #1d5b8a 100%)',
        boxShadow: '0 16px 40px rgba(11,36,60,.25)'
      }}>
        <Box sx={{ position: 'absolute', right: -60, top: -70, width: 260, height: 260, borderRadius: '50%', bgcolor: 'rgba(240,138,60,.22)' }} />
        <Box sx={{ position: 'relative', display: 'flex', alignItems: 'center', gap: 2, flexWrap: 'wrap' }}>
          <Avatar variant="rounded" src="/logo.svg" sx={{ width: 56, height: 56, bgcolor: 'rgba(255,255,255,.12)' }} />
          <Box sx={{ flexGrow: 1, minWidth: 240 }}>
            <Typography variant="overline" sx={{ color: '#f08a3c', letterSpacing: '.16em' }}>{today}</Typography>
            <Typography variant="h4" sx={{ mt: 0.3 }}>Bienvenido al panel de control</Typography>
            <Typography variant="body2" sx={{ color: 'rgba(255,255,255,.72)', mt: 0.5 }}>
              Resumen operativo de la base de datos CASTILLONV2
            </Typography>
          </Box>
          <Button component={Link} to="/catalogo/ventas" variant="contained" color="secondary" endIcon={<ArrowForwardIcon />}>
            Gestionar ventas
          </Button>
        </Box>
      </Box>

      {error && <Alert severity="warning" sx={{ mb: 3 }}>{error}</Alert>}
      {loading && <LinearProgress sx={{ mb: 3, borderRadius: 2 }} />}

      <Grid container spacing={2.5}>
        {cards.map((card) => {
          const Icon = card.icon;
          const entity = entityByKey[card.key];
          return (
            <Grid item xs={12} sm={6} md={4} lg={2.4} key={card.key}>
              <Card sx={{ height: '100%', transition: 'transform .18s, box-shadow .18s', '&:hover': { transform: 'translateY(-3px)', boxShadow: '0 14px 32px rgba(15,44,76,.16)' } }}>
                <CardActionArea component={Link} to={`/catalogo/${card.key}`} sx={{ height: '100%' }}>
                  <CardContent>
                    <Box sx={{ display: 'flex', alignItems: 'center', mb: 2 }}>
                      <Avatar variant="rounded" sx={{ bgcolor: `${card.color}18`, color: card.color, width: 42, height: 42 }}>
                        <Icon fontSize="small" />
                      </Avatar>
                    </Box>
                    <Typography variant="h4">{loading ? <CircularProgress size={26} /> : (stats[card.statKey] ?? '—')}</Typography>
                    <Typography color="text.secondary" variant="body2">{card.label}</Typography>
                    <Typography variant="caption" color="primary" sx={{ display: 'block', mt: 1.2, fontWeight: 700 }}>
                      Gestionar {entity?.label}
                    </Typography>
                  </CardContent>
                </CardActionArea>
              </Card>
            </Grid>
          );
        })}

        <Grid item xs={12} sm={6} md={4} lg={2.4}>
          <Card sx={{ height: '100%', background: 'linear-gradient(135deg, #f08a3c, #d8641c)', color: '#fff' }}>
            <CardContent>
              <Avatar variant="rounded" sx={{ bgcolor: 'rgba(255,255,255,.2)', width: 42, height: 42, mb: 2 }}>
                <AccountBalanceWalletIcon fontSize="small" />
              </Avatar>
              <Typography variant="h5">{loading ? <CircularProgress size={22} color="inherit" /> : `S/ ${money(stats.montoVentas)}`}</Typography>
              <Typography variant="body2" sx={{ opacity: .9 }}>Monto total de ventas</Typography>
            </CardContent>
          </Card>
        </Grid>
      </Grid>

      <Grid container spacing={2.5} sx={{ mt: 1 }}>
        <Grid item xs={12} md={7}>
          <Paper sx={{ p: 2.5, height: '100%' }}>
            <Typography variant="h6" gutterBottom>Últimas ventas</Typography>
            <Divider sx={{ mb: 1 }} />
            {(stats.ultimasVentas || []).slice(0, 5).map((sale) => (
              <Box key={sale.idVentas} sx={{ display: 'flex', alignItems: 'center', gap: 1.5, py: 1.1, borderBottom: '1px solid #eef2f6' }}>
                <Avatar sx={{ width: 36, height: 36, bgcolor: '#e7eff7', color: '#123a5e', fontSize: 13, fontWeight: 700 }}>
                  V{sale.idVentas}
                </Avatar>
                <Box sx={{ flexGrow: 1, minWidth: 0 }}>
                  <Typography variant="body2" fontWeight={700}>Venta #{sale.idVentas}</Typography>
                  <Typography variant="caption" color="text.secondary">
                    Cliente #{sale.idCliente} · {sale.fechaventa ? String(sale.fechaventa).slice(0, 10) : '—'}
                  </Typography>
                </Box>
                <Chip size="small" label={`S/ ${money(sale.totalpagar)}`} color="secondary" variant="outlined" />
              </Box>
            ))}
            {!loading && !(stats.ultimasVentas || []).length && (
              <Typography variant="body2" color="text.secondary" sx={{ py: 2 }}>No hay ventas registradas.</Typography>
            )}
          </Paper>
        </Grid>
        <Grid item xs={12} md={5}>
          <Paper sx={{ p: 2.5, height: '100%' }}>
            <Typography variant="h6" gutterBottom>Accesos rápidos</Typography>
            <Divider sx={{ mb: 2 }} />
            <Grid container spacing={1.5}>
              {['producto', 'cliente', 'empleado', 'ventas'].map((key) => (
                <Grid item xs={6} key={key}>
                  <Button
                    component={Link}
                    to={`/catalogo/${key}`}
                    fullWidth
                    variant="outlined"
                    startIcon={<BoltIcon />}
                    sx={{ justifyContent: 'flex-start', borderColor: '#dbe6f0' }}
                  >
                    {entityByKey[key]?.label}
                  </Button>
                </Grid>
              ))}
            </Grid>
            <Alert severity="info" sx={{ mt: 2.5, alignItems: 'center' }}>
              Usa el menú lateral para administrar las 25 tablas con CRUD completo.
            </Alert>
          </Paper>
        </Grid>
      </Grid>
    </Box>
  );
}
