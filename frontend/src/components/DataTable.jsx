import React, { useMemo, useState } from 'react';
import {
  Avatar, Box, Chip, IconButton, InputAdornment, Paper, Table,
  TableBody, TableCell, TableContainer, TableHead, TablePagination, TableRow,
  TextField, Tooltip, Typography
} from '@mui/material';
import SearchOutlinedIcon from '@mui/icons-material/SearchOutlined';
import EditIcon from '@mui/icons-material/Edit';
import DeleteIcon from '@mui/icons-material/Delete';

function formatValue(value, field, optionLabels) {
  if (value === null || value === undefined || value === '') return '—';
  if (field.options) {
    const option = field.options.find((item) => item.value === String(value).trim());
    if (option) return option.label;
  }
  if (field.fk && optionLabels?.[field.name]?.[value] !== undefined) {
    return optionLabels[field.name][value];
  }
  if (field.type === 'decimal' && !Number.isNaN(Number(value))) {
    return Number(value).toLocaleString('es-PE', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  }
  if (field.type === 'datetime') return String(value).replace('T', ' ').slice(0, 19);
  return String(value);
}

function initials(row, entity) {
  const text = String(row?.[entity.labelField] ?? '');
  return text.split(/\s+/).slice(0, 2).map((word) => word.charAt(0)).join('').toUpperCase() || '#';
}

export default function DataTable({ entity, rows, onEdit, onDelete, optionLabels, canEdit = true }) {
  const [query, setQuery] = useState('');
  const [page, setPage] = useState(0);
  const [rowsPerPage, setRowsPerPage] = useState(10);

  const fields = useMemo(
    () => entity.fields.filter((field) => field.name !== 'fotoUrl' && !field.listHidden).slice(0, 7),
    [entity]
  );

  const filtered = useMemo(() => {
    const term = query.trim().toLowerCase();
    if (!term) return rows;
    return rows.filter((row) => fields.some((field) =>
      String(formatValue(row[field.name], field, optionLabels)).toLowerCase().includes(term)));
  }, [rows, fields, query, optionLabels]);

  const visible = filtered.slice(page * rowsPerPage, page * rowsPerPage + rowsPerPage);

  return (
    <Paper sx={{ overflow: 'hidden' }}>
      <Box sx={{ display: 'flex', alignItems: 'center', gap: 1.5, p: 1.5, flexWrap: 'wrap', borderBottom: '1px solid #e8eef4' }}>
        <TextField
          size="small"
          placeholder={`Buscar en ${entity.label}...`}
          value={query}
          onChange={(event) => { setQuery(event.target.value); setPage(0); }}
          InputProps={{
            startAdornment: <InputAdornment position="start"><SearchOutlinedIcon fontSize="small" /></InputAdornment>
          }}
          sx={{ width: { xs: '100%', sm: 280 } }}
        />
        <Chip size="small" variant="outlined" label={`${filtered.length} de ${rows.length} registros`} />
        {!canEdit && (
          <Chip size="small" color="info" variant="outlined" label="Solo lectura" sx={{ ml: 'auto' }} />
        )}
      </Box>

      <TableContainer sx={{ maxWidth: '100%', maxHeight: 600 }}>
        <Table size="small" stickyHeader>
          <TableHead>
            <TableRow>
              {entity.hasPhoto && <TableCell sx={{ fontWeight: 800 }}>Foto</TableCell>}
              <TableCell sx={{ fontWeight: 800 }}>ID</TableCell>
              {fields.map((field) => (
                <TableCell key={field.name} sx={{ fontWeight: 800, whiteSpace: 'nowrap' }}>
                  {field.label}
                </TableCell>
              ))}
              <TableCell align="right" sx={{ fontWeight: 800 }}>Acciones</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {visible.map((row) => (
              <TableRow key={row[entity.idField]} hover sx={{ transition: 'background .15s' }}>
                {entity.hasPhoto && (
                  <TableCell>
                    <Avatar
                      variant="rounded"
                      src={row.fotoUrl || undefined}
                      sx={{ width: 42, height: 42, bgcolor: '#dce8f3', color: '#123a5e', fontSize: 13, fontWeight: 700 }}
                    >
                      {initials(row, entity)}
                    </Avatar>
                  </TableCell>
                )}
                <TableCell sx={{ fontWeight: 700, color: 'primary.main' }}>{row[entity.idField]}</TableCell>
                {fields.map((field) => (
                  <TableCell key={field.name} sx={{ whiteSpace: 'nowrap', maxWidth: 260, overflow: 'hidden', textOverflow: 'ellipsis' }}>
                    {formatValue(row[field.name], field, optionLabels)}
                  </TableCell>
                ))}
                <TableCell align="right" sx={{ whiteSpace: 'nowrap' }}>
                  {canEdit ? (
                    <>
                      <Tooltip title="Editar"><IconButton size="small" onClick={() => onEdit(row)}><EditIcon fontSize="small" /></IconButton></Tooltip>
                      <Tooltip title="Eliminar"><IconButton size="small" color="error" onClick={() => onDelete(row)}><DeleteIcon fontSize="small" /></IconButton></Tooltip>
                    </>
                  ) : (
                    <Typography variant="caption" color="text.secondary">Ver detalle</Typography>
                  )}
                </TableCell>
              </TableRow>
            ))}
            {!visible.length && (
              <TableRow>
                <TableCell colSpan={fields.length + (entity.hasPhoto ? 3 : 2)} align="center" sx={{ py: 5 }}>
                  <SearchOutlinedIcon sx={{ fontSize: 36, color: '#c0cedd' }} />
                  <Typography color="text.secondary" sx={{ mt: 1 }}>No se encontraron registros</Typography>
                </TableCell>
              </TableRow>
            )}
          </TableBody>
        </Table>
      </TableContainer>

      <TablePagination
        component="div"
        count={filtered.length}
        page={page}
        onPageChange={(event, nextPage) => setPage(nextPage)}
        rowsPerPage={rowsPerPage}
        onRowsPerPageChange={(event) => { setRowsPerPage(Number(event.target.value)); setPage(0); }}
        rowsPerPageOptions={[10, 25, 50]}
        labelRowsPerPage="Filas por página:"
        labelDisplayedRows={({ from, to, count }) => `${from}–${to} de ${count}`}
      />
    </Paper>
  );
}
