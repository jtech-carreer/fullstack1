import { createHttpClient } from './httpClient';
import { createTaskApiService } from './taskApi';

/**
 * API Configuration
 */
const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || '/api';
const API_TIMEOUT = Number(import.meta.env.VITE_API_TIMEOUT) || 30000;

/**
 * HTTP Client instance
 */
export const httpClient = createHttpClient({
  baseURL: API_BASE_URL,
  timeout: API_TIMEOUT
});

/**
 * Task API Service instance
 */
export const taskApiService = createTaskApiService(httpClient);

/**
 * Export services
 */
export { HttpClient, createHttpClient } from './httpClient';
export { TaskApiService, createTaskApiService } from './taskApi';
