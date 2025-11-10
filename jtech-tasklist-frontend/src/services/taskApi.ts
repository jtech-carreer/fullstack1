import type {
  IApiService,
  ITask,
  ICreateTaskRequest,
  IUpdateTaskRequest,
  IHttpClient
} from '@/types';

/**
 * Task API Service Implementation
 * Implements all task-related API operations
 */
export class TaskApiService implements IApiService {
  private readonly httpClient: IHttpClient;
  private readonly basePath = '/tasks';

  constructor(httpClient: IHttpClient) {
    this.httpClient = httpClient;
  }

  /**
   * Fetch all tasks
   */
  async getTasks(): Promise<ITask[]> {
    return this.httpClient.get<ITask[]>(this.basePath);
  }

  /**
   * Fetch a single task by ID
   */
  async getTaskById(id: string): Promise<ITask> {
    return this.httpClient.get<ITask>(`${this.basePath}/${id}`);
  }

  /**
   * Create a new task
   */
  async createTask(task: ICreateTaskRequest): Promise<ITask> {
    return this.httpClient.post<ITask>(this.basePath, task);
  }

  /**
   * Update an existing task
   */
  async updateTask(id: string, task: IUpdateTaskRequest): Promise<ITask> {
    return this.httpClient.put<ITask>(`${this.basePath}/${id}`, task);
  }

  /**
   * Delete a task
   */
  async deleteTask(id: string): Promise<void> {
    return this.httpClient.delete<void>(`${this.basePath}/${id}`);
  }
}

/**
 * Create Task API Service instance
 */
export function createTaskApiService(httpClient: IHttpClient): IApiService {
  return new TaskApiService(httpClient);
}
