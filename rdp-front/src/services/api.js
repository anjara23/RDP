import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

export const fetchState = () => axios.get(`${API_BASE_URL}/state`).then(res => res.data);

export const addTables = (count) => axios.post(`${API_BASE_URL}/tables`, { count });

export const addClient = (reserved) => axios.post(`${API_BASE_URL}/clients`, { reserved });

export const installClient = () => axios.post(`${API_BASE_URL}/transitions/T2/install`);

export const releaseClient = () => axios.post(`${API_BASE_URL}/transitions/T3/release`);