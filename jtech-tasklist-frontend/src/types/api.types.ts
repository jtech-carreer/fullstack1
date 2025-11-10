import type {
  ITask,
  ICreateTaskRequest,
  IUpdateTaskRequest,
  ITaskResponse,
  ITaskListResponse
} from '@/types/task.types';

/**
 * API Service Interface
 * Defines contract for interacting with the backend API
 */
export interface IApiService {
  /**
   * Fetch all tasks
   * @returns Promise with list of tasks
   */
  getTasks(): Promise<ITask[]>;

  /**
   * Fetch a single task by ID
   * @param id - Task identifier
   * @returns Promise with task details
   */
  getTaskById(id: string): Promise<ITask>;

  /**
   * Create a new task
   * @param task - Task creation data
   * @returns Promise with created task
   */
  createTask(task: ICreateTaskRequest): Promise<ITask>;

  /**
   * Update an existing task
   * @param id - Task identifier
   * @param task - Task update data
   * @returns Promise with updated task
   */
  updateTask(id: string, task: IUpdateTaskRequest): Promise<ITask>;

  /**
   * Delete a task
   * @param id - Task identifier
   * @returns Promise indicating success
   */
  deleteTask(id: string): Promise<void>;
}

/**
 * HTTP Client Configuration
 */
export interface IHttpClientConfig {
  baseURL: string;
  timeout?: number;
  headers?: Record<string, string>;
}

/**
 * HTTP Request Options
 */
export interface IHttpRequestOptions {
  method: 'GET' | 'POST' | 'PUT' | 'DELETE' | 'PATCH';
  headers?: Record<string, string>;
  body?: unknown;
  signal?: AbortSignal;
}

/**
 * HTTP Client Interface
 * Abstraction for HTTP operations
 */
export interface IHttpClient {
  get<T>(url: string, options?: Partial<IHttpRequestOptions>): Promise<T>;
  post<T>(url: string, data: unknown, options?: Partial<IHttpRequestOptions>): Promise<T>;
  put<T>(url: string, data: unknown, options?: Partial<IHttpRequestOptions>): Promise<T>;
  delete<T>(url: string, options?: Partial<IHttpRequestOptions>): Promise<T>;
}
