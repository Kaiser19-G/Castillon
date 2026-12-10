import React, { createContext, useCallback, useContext, useEffect, useMemo, useState } from 'react';
import {
  changePasswordRequest, getToken, loginRequest, meRequest, setToken
} from '../api/client';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(Boolean(getToken()));

  useEffect(() => {
    if (!getToken()) {
      setLoading(false);
      return;
    }
    let active = true;
    meRequest()
      .then((response) => { if (active) setUser(response.data); })
      .catch(() => { if (active) { setToken(null); setUser(null); } })
      .finally(() => { if (active) setLoading(false); });
    return () => { active = false; };
  }, []);

  const login = useCallback(async (logeo, clave) => {
    const response = await loginRequest({ logeo, clave });
    setToken(response.data.token);
    setUser(response.data.usuario);
    return response.data.usuario;
  }, []);

  const logout = useCallback(() => {
    setToken(null);
    setUser(null);
  }, []);

  const changePassword = useCallback(async (payload) => {
    await changePasswordRequest(payload);
  }, []);

  const isAdmin = useMemo(() => Boolean(user?.roles?.includes('ROLE_ADMIN')), [user]);

  const canWrite = useCallback((entityKey) => {
    if (isAdmin) return true;
    const roles = user?.roles || [];
    const canOperate = roles.includes('ROLE_CAJERO') || roles.includes('ROLE_GERENTE');
    return canOperate && ['ventas', 'pedidos', 'detalle-pedido', 'cliente'].includes(entityKey);
  }, [isAdmin, user]);

  const value = useMemo(() => ({
    user, loading, isAdmin, canWrite, login, logout, changePassword
  }), [user, loading, isAdmin, canWrite, login, logout, changePassword]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (!context) throw new Error('useAuth debe usarse dentro de AuthProvider');
  return context;
}
