import React, { useMemo, useState } from 'react';
import { NavLink, Outlet, useLocation } from 'react-router-dom';
import {
  AppBar, Avatar, Box, Button, Chip, Divider, Drawer, IconButton, InputAdornment,
  List, ListItemButton, ListItemIcon, ListItemText, Menu, MenuItem, TextField,
  Toolbar, Tooltip, Typography
} from '@mui/material';
import DashboardIcon from '@mui/icons-material/Dashboard';
import MenuIcon from '@mui/icons-material/Menu';
import SearchIcon from '@mui/icons-material/Search';
import CircleIcon from '@mui/icons-material/Circle';
import PersonOutlineIcon from '@mui/icons-material/PersonOutline';
import SettingsIcon from '@mui/icons-material/Settings';
import LogoutIcon from '@mui/icons-material/Logout';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';
import { entities, groups } from '../api/registry';
import { useAuth } from '../auth/AuthContext';
import AccountDialog from './AccountDialog';

const drawerWidth = 272;
const restrictedKeys = ['ventas', 'pedidos', 'cliente', 'producto'];

export default function Layout() {
  const [mobileOpen, setMobileOpen] = useState(false);
  const [search, setSearch] = useState('');
  const [accountOpen, setAccountOpen] = useState(false);
  const [menuAnchor, setMenuAnchor] = useState(null);
  const location = useLocation();
  const { user, isAdmin, logout } = useAuth();

  const visibleEntities = useMemo(
    () => (isAdmin ? entities : entities.filter((entity) => restrictedKeys.includes(entity.key))),
    [isAdmin]
  );

  const matches = (entity) => `${entity.label} ${entity.table} ${entity.group}`
    .toLowerCase().includes(search.trim().toLowerCase());
  const visibleGroups = groups
    .map((group) => ({ group, items: visibleEntities.filter((entity) => entity.group === group && matches(entity)) }))
    .filter((entry) => entry.items.length);

  const drawer = (
    <div>
      <Toolbar sx={{ gap: 1.2 }}>
        <Box component="img" src="/logo.svg" alt="Logo" sx={{ width: 38, height: 38 }} />
        <Box>
          <Typography variant="subtitle1" fontWeight={800} lineHeight={1.1} sx={{ color: '#fff', letterSpacing: '.02em' }}>
            CASTILLON V2
          </Typography>
          <Typography variant="caption" sx={{ color: 'rgba(255,255,255,.6)' }}>
            Suite comercial y administrativa
          </Typography>
        </Box>
      </Toolbar>
      <Box sx={{ px: 2, pb: 1.5 }}>
        <TextField
          fullWidth
          size="small"
          placeholder="Buscar módulo..."
          value={search}
          onChange={(event) => setSearch(event.target.value)}
          InputProps={{
            startAdornment: <InputAdornment position="start"><SearchIcon sx={{ color: 'rgba(255,255,255,.6)', fontSize: 18 }} /></InputAdornment>
          }}
          sx={{
            '& .MuiOutlinedInput-root': {
              color: '#fff',
              backgroundColor: 'rgba(255,255,255,.07)',
              fontSize: 13,
              fieldset: { borderColor: 'rgba(255,255,255,.2)' },
              '&:hover fieldset': { borderColor: 'rgba(255,255,255,.45)' },
              '&.Mui-focused fieldset': { borderColor: '#f08a3c' }
            },
            '& input::placeholder': { color: 'rgba(255,255,255,.55)' }
          }}
        />
      </Box>
      <Divider sx={{ borderColor: 'rgba(255,255,255,.1)' }} />
      <Box sx={{ maxHeight: 'calc(100vh - 190px)', overflowY: 'auto', pb: 2 }}>
        <List dense sx={{ mt: 1 }}>
          <ListItemButton component={NavLink} to="/" selected={location.pathname === '/'} sx={navSx}>
            <ListItemIcon sx={{ color: 'inherit', minWidth: 36 }}><DashboardIcon fontSize="small" /></ListItemIcon>
            <ListItemText primary="Panel principal" />
          </ListItemButton>
        </List>
        <Divider sx={{ borderColor: 'rgba(255,255,255,.08)', mx: 2 }} />
        {visibleGroups.map(({ group, items }) => (
          <div key={group}>
            <Typography variant="overline" sx={{ px: 2.5, pt: 1.6, pb: 0.4, display: 'block', color: '#f08a3c', letterSpacing: '.12em', fontSize: 10 }}>
              {group}
            </Typography>
            <List dense>
              {items.map((entity) => (
                <ListItemButton
                  key={entity.key}
                  component={NavLink}
                  to={`/catalogo/${entity.key}`}
                  selected={location.pathname === `/catalogo/${entity.key}`}
                  sx={navSx}
                >
                  <ListItemIcon sx={{ color: 'inherit', minWidth: 36 }}>
                    <CircleIcon sx={{ fontSize: 8, color: '#f08a3c' }} />
                  </ListItemIcon>
                  <ListItemText
                    primary={entity.label}
                    secondary={entity.table}
                    secondaryTypographyProps={{ sx: { color: 'rgba(255,255,255,.38)', fontSize: 10 } }}
                  />
                </ListItemButton>
              ))}
            </List>
          </div>
        ))}
        {!visibleGroups.length && (
          <Typography variant="caption" sx={{ px: 2.5, color: 'rgba(255,255,255,.5)' }}>
            Sin resultados para “{search}”
          </Typography>
        )}
      </Box>
    </div>
  );

  return (
    <Box sx={{ display: 'flex', minHeight: '100vh' }}>
      <AppBar position="fixed" sx={{ zIndex: (theme) => theme.zIndex.drawer + 1 }}>
        <Toolbar>
          <IconButton color="inherit" edge="start" onClick={() => setMobileOpen(true)} sx={{ mr: 1, display: { sm: 'none' } }}>
            <MenuIcon />
          </IconButton>
          <Box component="img" src="/logo.svg" alt="Logo" sx={{ width: 32, height: 32, mr: 1.3, display: { xs: 'none', sm: 'block' } }} />
          <Typography variant="h6" noWrap sx={{ fontSize: { xs: 15, sm: 18 } }}>
            Sistema Comercial y Administrativo
          </Typography>
          <Box sx={{ ml: 'auto', display: 'flex', alignItems: 'center', gap: 1.2 }}>
            <Chip
              size="small"
              label={user?.tipoUsuario || 'Usuario'}
              color={isAdmin ? 'secondary' : 'default'}
              sx={{ display: { xs: 'none', md: 'inline-flex' }, bgcolor: isAdmin ? undefined : 'rgba(255,255,255,.12)', color: '#fff', fontSize: 11 }}
            />
            <Button
              onClick={(event) => setMenuAnchor(event.currentTarget)}
              endIcon={<ExpandMoreIcon />}
              sx={{ color: '#fff', textTransform: 'none', p: 0.5 }}
            >
              <Avatar src={user?.fotoUrl || undefined} sx={{ width: 34, height: 34, bgcolor: '#f08a3c', color: '#0b243c', fontSize: 13, fontWeight: 800, mr: 1 }}>
                {user?.logeo?.charAt(0).toUpperCase() || 'U'}
              </Avatar>
              <Box sx={{ textAlign: 'left', display: { xs: 'none', lg: 'block' } }}>
                <Typography variant="caption" lineHeight={1.1} sx={{ display: 'block', fontWeight: 700 }}>{user?.logeo}</Typography>
                <Typography variant="caption" sx={{ color: 'rgba(255,255,255,.6)', fontSize: 10 }}>Mi cuenta</Typography>
              </Box>
            </Button>
            <Menu
              anchorEl={menuAnchor}
              open={Boolean(menuAnchor)}
              onClose={() => setMenuAnchor(null)}
              anchorOrigin={{ vertical: 'bottom', horizontal: 'right' }}
              transformOrigin={{ vertical: 'top', horizontal: 'right' }}
            >
              <MenuItem disabled sx={{ gap: 1.2 }}>
                <PersonOutlineIcon fontSize="small" />
                <Box>
                  <Typography variant="body2" fontWeight={700}>{user?.logeo}</Typography>
                  <Typography variant="caption" color="text.secondary">{user?.tipoUsuario}</Typography>
                </Box>
              </MenuItem>
              <Divider />
              <MenuItem onClick={() => { setAccountOpen(true); setMenuAnchor(null); }} sx={{ gap: 1.2 }}>
                <SettingsIcon fontSize="small" /> Mi cuenta / cambiar clave
              </MenuItem>
              <MenuItem onClick={logout} sx={{ gap: 1.2, color: 'error.main' }}>
                <LogoutIcon fontSize="small" /> Cerrar sesión
              </MenuItem>
            </Menu>
          </Box>
        </Toolbar>
      </AppBar>

      <Box component="nav" sx={{ width: { sm: drawerWidth }, flexShrink: { sm: 0 } }}>
        <Drawer
          variant="temporary"
          open={mobileOpen}
          onClose={() => setMobileOpen(false)}
          ModalProps={{ keepMounted: true }}
          sx={{
            display: { xs: 'block', sm: 'none' },
            '& .MuiDrawer-paper': { width: drawerWidth, boxSizing: 'border-box', bgcolor: '#0b243c', color: '#e6eef7', borderRight: 'none' }
          }}
        >
          {drawer}
        </Drawer>
        <Drawer
          variant="permanent"
          open
          sx={{
            display: { xs: 'none', sm: 'block' },
            '& .MuiDrawer-paper': { width: drawerWidth, boxSizing: 'border-box', bgcolor: '#0b243c', color: '#e6eef7', borderRight: 'none' }
          }}
        >
          {drawer}
        </Drawer>
      </Box>

      <Box component="main" className="fade-in" sx={{ flexGrow: 1, minWidth: 0, p: { xs: 2, sm: 3 }, width: { sm: `calc(100% - ${drawerWidth}px)` } }}>
        <Toolbar />
        <Outlet />
      </Box>
      <AccountDialog open={accountOpen} onClose={() => setAccountOpen(false)} />
    </Box>
  );
}

const navSx = {
  mx: 1,
  borderRadius: 2,
  color: 'rgba(230,238,247,.82)',
  '& .MuiListItemText-primary': { fontSize: 13, fontWeight: 600 },
  '&:hover': { bgcolor: 'rgba(255,255,255,.07)', color: '#fff' },
  '&.Mui-selected': {
    bgcolor: 'rgba(240,138,60,.18)',
    color: '#fff',
    boxShadow: 'inset 3px 0 0 #f08a3c'
  },
  '&.Mui-selected:hover': { bgcolor: 'rgba(240,138,60,.26)' }
};
