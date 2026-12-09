import { createTheme } from '@mui/material/styles';

const theme = createTheme({
  palette: {
    mode: 'light',
    primary: { main: '#123a5e', dark: '#0b243c', light: '#2b5a86' },
    secondary: { main: '#f08a3c', dark: '#d8641c', light: '#ffb27a' },
    background: { default: '#f4f7fb', paper: '#ffffff' },
    text: { primary: '#14293d', secondary: '#64748b' },
    success: { main: '#1f9d76' }
  },
  typography: {
    fontFamily: 'Roboto, Arial, sans-serif',
    h4: { fontWeight: 800, letterSpacing: '-0.02em' },
    h5: { fontWeight: 700 },
    h6: { fontWeight: 700 },
    button: { textTransform: 'none', fontWeight: 700 }
  },
  shape: { borderRadius: 12 },
  components: {
    MuiAppBar: {
      styleOverrides: {
        root: {
          background: 'linear-gradient(90deg, #0b243c 0%, #123a5e 62%, #1b4d76 100%)',
          boxShadow: '0 4px 24px rgba(11, 36, 60, 0.28)'
        }
      }
    },
    MuiPaper: {
      styleOverrides: {
        root: { backgroundImage: 'none', boxShadow: '0 8px 30px rgba(15, 44, 76, 0.08)' }
      }
    },
    MuiButton: {
      styleOverrides: { root: { borderRadius: 10, paddingInline: 16 } }
    },
    MuiTableCell: {
      styleOverrides: {
        head: { backgroundColor: '#f6f9fc', fontWeight: 800, color: '#334e68' },
        root: { borderColor: '#e8eef4' }
      }
    },
    MuiChip: {
      styleOverrides: { root: { fontWeight: 700 } }
    },
    MuiTooltip: {
      styleOverrides: { tooltip: { fontSize: 12 } }
    }
  }
});

export default theme;
