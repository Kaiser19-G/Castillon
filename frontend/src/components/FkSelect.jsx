import React, { useEffect, useState } from 'react';
import { FormControl, FormHelperText, InputLabel, MenuItem, Select } from '@mui/material';
import api from '../api/client';
import { entityByKey } from '../api/registry';

export default function FkSelect({ field, value, onChange, error }) {
  const [options, setOptions] = useState([]);
  const refEntity = entityByKey[field.fk.key];

  useEffect(() => {
    let active = true;
    api.get(`/${field.fk.key}`)
      .then((response) => {
        if (!active) return;
        const rows = response.data || [];
        setOptions(rows.map((row) => {
          const id = row[refEntity.idField];
          const label = row[field.fk.labelField] ?? id;
          return { value: id, label: `${id} — ${label}` };
        }));
      })
      .catch(() => { if (active) setOptions([]); });
    return () => { active = false; };
  }, [field.fk.key, field.fk.labelField, refEntity.idField]);

  return (
    <FormControl fullWidth size="small" error={Boolean(error)}>
      <InputLabel id={`fk-${field.name}`}>{field.label}</InputLabel>
      <Select
        labelId={`fk-${field.name}`}
        label={field.label}
        value={value ?? ''}
        onChange={(event) => onChange(event.target.value === '' ? null : Number(event.target.value))}
      >
        <MenuItem value=""><em>Ninguno</em></MenuItem>
        {options.map((option) => (
          <MenuItem key={option.value} value={option.value}>{option.label}</MenuItem>
        ))}
      </Select>
      {error && <FormHelperText>{error}</FormHelperText>}
    </FormControl>
  );
}
