/**
 * Task Status Enum
 * Represents all possible states of a task
 */
export enum TaskStatus {
  PENDING = 'PENDING',
  IN_PROGRESS = 'IN_PROGRESS',
  COMPLETED = 'COMPLETED',
  CANCELLED = 'CANCELLED'
}

/**
 * Task Interface
 * Core domain model for a task entity
 */
export interface ITask {
  id: string;
  title: string;
  description: string;
  status: TaskStatus;
  createdAt: string;
  updatedAt: string;
}

/**
 * Create Task Request DTO
 * Data Transfer Object for creating a new task
 */
export interface ICreateTaskRequest {
  title: string;
  description: string;
  status?: TaskStatus;
}

/**
 * Update Task Request DTO
 * Data Transfer Object for updating an existing task
 */
export interface IUpdateTaskRequest {
  title?: string;
  description?: string;
  status?: TaskStatus;
}

/**
 * Task Response DTO
 * Standardized API response for task operations
 */
export interface ITaskResponse {
  success: boolean;
  data: ITask;
  message?: string;
}

/**
 * Task List Response DTO
 * Standardized API response for listing tasks
 */
export interface ITaskListResponse {
  success: boolean;
  data: ITask[];
  total: number;
  message?: string;
}

/**
 * API Error Response
 * Standardized error response structure
 */
export interface IApiError {
  success: false;
  error: {
    code: string;
    message: string;
    details?: unknown;
  };
  timestamp: string;
}

/**
 * Type guard to check if response is an error
 */
export function isApiError(response: unknown): response is IApiError {
  return (
    typeof response === 'object' &&
    response !== null &&
    'success' in response &&
    response.success === false &&
    'error' in response
  );
}
