/**
 * Route Names Enum
 * Centralized route name constants
 */
export enum RouteName {
  HOME = 'home',
  TASKS = 'tasks',
  TASK_DETAILS = 'task-details',
  TASK_CREATE = 'task-create',
  TASK_EDIT = 'task-edit',
  ABOUT = 'about',
  NOT_FOUND = 'not-found'
}

/**
 * Route Params Interface
 * Type-safe route parameters
 */
export interface IRouteParams {
  id?: string;
  [key: string]: string | undefined;
}

/**
 * Route Query Interface
 * Type-safe query parameters
 */
export interface IRouteQuery {
  status?: string;
  search?: string;
  page?: string;
  limit?: string;
  [key: string]: string | undefined;
}

/**
 * Navigation Guard Context
 */
export interface INavigationContext {
  from: {
    name: string | null;
    path: string;
  };
  to: {
    name: string | null;
    path: string;
  };
}
