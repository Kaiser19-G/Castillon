import axios from 'axios';

const baseURL = import.meta.env.VITE_API_URL || '/api';
const TOKEN_KEY = 'castillon_token';

export const getToken = () => localStorage.getItem(TOKEN_KEY);
export const setToken = (token) => {
  if (token) localStorage.setItem(TOKEN_KEY, token);
  else localStorage.removeItem(TOKEN_KEY);
};

const api = axios.create({
  baseURL,
  timeout: 30000,
  headers: { 'Content-Type': 'application/json' }
});

api.interceptors.request.use((config) => {
  const token = getToken();
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

api.interceptors.response.use(
  (response) => response.data,
  (error) => {
    if (error.response?.status === 401 && !error.config?.url?.includes('/auth/login')) {
      setToken(null);
      if (window.location.pathname !== '/login') window.location.assign('/login');
    }
    const data = error.response?.data;
    const message = typeof data?.message === 'string'
      ? data.message
      : data?.message
        ? Object.values(data.message).join('; ')
        : error.message || 'Error de comunicación con el servidor';
    return Promise.reject(new Error(message));
  }
);

export const loginRequest = (payload) => api.post('/auth/login', payload);
export const meRequest = () => api.get('/auth/me');
export const changePasswordRequest = (payload) => api.post('/auth/cambiar-clave', payload);
export const listEntities = (key) => api.get(`/${key}`);
export const getEntity = (key, id) => api.get(`/${key}/${id}`);
export const createEntity = (key, payload) => api.post(`/${key}`, payload);
export const updateEntity = (key, id, payload) => api.put(`/${key}/${id}`, payload);
export const deleteEntity = (key, id) => api.delete(`/${key}/${id}`);
export const getDashboard = () => api.get('/dashboard');
export const deleteImage = (url) => api.delete('/archivos', { params: { url } });

export default api;
