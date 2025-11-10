import type { ITask, TaskStatus } from '@/types/task.types';

/**
 * Task Store State Interface
 * Defines the shape of the task store state
 */
export interface ITaskStoreState {
  tasks: ITask[];
  currentTask: ITask | null;
  loading: boolean;
  error: string | null;
}

/**
 * Task Store Getters Interface
 * Defines computed properties for the task store
 */
export interface ITaskStoreGetters {
  /**
   * Get tasks filtered by status
   */
  tasksByStatus: (status: TaskStatus) => ITask[];

  /**
   * Get total count of tasks
   */
  totalTasks: number;

  /**
   * Get count of pending tasks
   */
  pendingTasksCount: number;

  /**
   * Get count of completed tasks
   */
  completedTasksCount: number;

  /**
   * Check if store is in loading state
   */
  isLoading: boolean;

  /**
   * Check if there's an error
   */
  hasError: boolean;
}

/**
 * Task Store Actions Interface
 * Defines available actions in the task store
 */
export interface ITaskStoreActions {
  /**
   * Fetch all tasks from API
   */
  fetchTasks(): Promise<void>;

  /**
   * Fetch a single task by ID
   * @param id - Task identifier
   */
  fetchTaskById(id: string): Promise<void>;

  /**
   * Create a new task
   * @param title - Task title
   * @param description - Task description
   * @param status - Initial task status
   */
  createTask(title: string, description: string, status?: TaskStatus): Promise<void>;

  /**
   * Update an existing task
   * @param id - Task identifier
   * @param updates - Partial task updates
   */
  updateTask(id: string, updates: Partial<ITask>): Promise<void>;

  /**
   * Delete a task
   * @param id - Task identifier
   */
  deleteTask(id: string): Promise<void>;

  /**
   * Clear error state
   */
  clearError(): void;

  /**
   * Clear current task
   */
  clearCurrentTask(): void;
}

/**
 * Complete Task Store Interface
 * Combines state, getters, and actions
 */
export interface ITaskStore extends ITaskStoreState, ITaskStoreGetters, ITaskStoreActions {}
