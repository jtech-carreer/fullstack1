/**
 * Central Type Exports
 * Re-export all types for easy importing
 */

// Task Types
export type {
  ITask,
  ICreateTaskRequest,
  IUpdateTaskRequest,
  ITaskResponse,
  ITaskListResponse,
  IApiError
} from './task.types';

export { TaskStatus, isApiError } from './task.types';

// API Types
export type {
  IApiService,
  IHttpClient,
  IHttpClientConfig,
  IHttpRequestOptions
} from './api.types';

// Store Types
export type {
  ITaskStore,
  ITaskStoreState,
  ITaskStoreGetters,
  ITaskStoreActions
} from './store.types';

// Router Types
export type {
  IRouteParams,
  IRouteQuery,
  INavigationContext
} from './router.types';

export { RouteName } from './router.types';

// Component Types
export type {
  ITaskCardProps,
  ITaskCardEmits,
  ITaskFormProps,
  ITaskFormEmits,
  ITaskFormData,
  ITaskListProps,
  ITaskListEmits,
  IStatusBadgeProps,
  ILoadingSpinnerProps,
  IErrorAlertProps,
  IErrorAlertEmits,
  IConfirmationDialogProps,
  IConfirmationDialogEmits
} from './components.types';

/**
 * Utility Types
 */

/**
 * Make all properties optional recursively
 */
export type DeepPartial<T> = {
  [P in keyof T]?: T[P] extends object ? DeepPartial<T[P]> : T[P];
};

/**
 * Make specific properties required
 */
export type RequireProps<T, K extends keyof T> = T & Required<Pick<T, K>>;

/**
 * Make specific properties optional
 */
export type OptionalProps<T, K extends keyof T> = Omit<T, K> & Partial<Pick<T, K>>;

/**
 * Extract keys of type T that have value type V
 */
export type KeysOfType<T, V> = {
  [K in keyof T]: T[K] extends V ? K : never;
}[keyof T];

/**
 * Async function type
 */
export type AsyncFunction<T = void> = (...args: any[]) => Promise<T>;

/**
 * Callback function type
 */
export type Callback<T = void> = (...args: any[]) => T;
