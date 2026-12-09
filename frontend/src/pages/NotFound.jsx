import React from 'react';
import { Link } from 'react-router-dom';
import { Box, Button, Typography } from '@mui/material';

export default function NotFound() {
  return (
    <Box sx={{ textAlign: 'center', mt: 10 }}>
      <Typography variant="h2" color="primary">404</Typography>
      <Typography variant="h5" gutterBottom>Página no encontrada</Typography>
      <Button component={Link} to="/" variant="contained">Volver al panel</Button>
    </Box>
  );
}
