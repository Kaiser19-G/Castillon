import React, { useEffect, useMemo, useState } from 'react';
import { Autocomplete, TextField } from '@mui/material';
import api from '../api/client';
import { entityByKey } from '../api/registry';

/** Desplegable con buscador para elegir un registro relacionado (FK). */
export default function FkSelect({ field, value, onChange, error }) {
  const [options, setOptions] = useState([]);
  const [loading, setLoading] = useState(true);
  const refEntity = entityByKey[field.fk.key];

  useEffect(() => {
    let active = true;
    setLoading(true);
    api.get(`/${field.fk.key}`)
      .then((response) => {
        if (!active) return;
        const rows = response.data || [];
        setOptions(rows.map((row) => {
          const id = row[refEntity.idField];
          const label = row[field.fk.labelField] ?? row[refEntity.labelField] ?? id;
          return { value: id, label: `${id} — ${String(label).trim()}` };
        }));
      })
      .catch(() => { if (active) setOptions([]); })
      .finally(() => { if (active) setLoading(false); });
    return () => { active = false; };
  }, [field.fk.key, field.fk.labelField, refEntity.idField, refEntity.labelField]);

  const selected = useMemo(
    () => options.find((option) => option.value === value) || null,
    [options, value]
  );

  return (
    <Autocomplete
      size="small"
      options={options}
      loading={loading}
      value={selected}
      onChange={(_event, option) => onChange(option ? Number(option.value) : null)}
      isOptionEqualToValue={(option, current) => option.value === current.value}
      getOptionLabel={(option) => option.label}
      noOptionsText="Sin resultados"
      loadingText="Cargando..."
      renderInput={(params) => (
        <TextField
          {...params}
          label={field.label}
          required={field.required}
          error={Boolean(error)}
          helperText={error || field.helper || ''}
        />
      )}
    />
  );
}
