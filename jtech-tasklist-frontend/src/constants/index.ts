/**
 * Application Constants
 */

/**
 * API Endpoints
 */
export const API_ENDPOINTS = {
  TASKS: '/tasks',
  HEALTH: '/actuator/health'
} as const;

/**
 * HTTP Status Codes
 */
export const HTTP_STATUS = {
  OK: 200,
  CREATED: 201,
  NO_CONTENT: 204,
  BAD_REQUEST: 400,
  UNAUTHORIZED: 401,
  FORBIDDEN: 403,
  NOT_FOUND: 404,
  INTERNAL_SERVER_ERROR: 500
} as const;

/**
 * Task Status Labels
 */
export const TASK_STATUS_LABELS = {
  PENDING: 'Pendente',
  IN_PROGRESS: 'Em Progresso',
  COMPLETED: 'Concluída',
  CANCELLED: 'Cancelada'
} as const;

/**
 * Task Status Colors
 */
export const TASK_STATUS_COLORS = {
  PENDING: '#fbbf24',
  IN_PROGRESS: '#3b82f6',
  COMPLETED: '#10b981',
  CANCELLED: '#ef4444'
} as const;

/**
 * Application Settings
 */
export const APP_SETTINGS = {
  DEFAULT_PAGE_SIZE: 20,
  MAX_TITLE_LENGTH: 255,
  MAX_DESCRIPTION_LENGTH: 5000,
  DEBOUNCE_DELAY: 300,
  TOAST_DURATION: 3000
} as const;

/**
 * Error Messages
 */
export const ERROR_MESSAGES = {
  NETWORK_ERROR: 'Erro de conexão. Verifique sua internet.',
  TIMEOUT_ERROR: 'Tempo de requisição esgotado.',
  SERVER_ERROR: 'Erro no servidor. Tente novamente mais tarde.',
  NOT_FOUND: 'Recurso não encontrado.',
  VALIDATION_ERROR: 'Dados inválidos. Verifique os campos.',
  UNAUTHORIZED: 'Não autorizado. Faça login novamente.'
} as const;

/**
 * Success Messages
 */
export const SUCCESS_MESSAGES = {
  TASK_CREATED: 'Tarefa criada com sucesso!',
  TASK_UPDATED: 'Tarefa atualizada com sucesso!',
  TASK_DELETED: 'Tarefa excluída com sucesso!',
  TASK_STATUS_CHANGED: 'Status alterado com sucesso!'
} as const;
