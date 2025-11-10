/**
 * Component Props Interfaces
 * Type-safe component properties
 */

import type { ITask, TaskStatus } from './task.types';

/**
 * Task Card Component Props
 */
export interface ITaskCardProps {
  task: ITask;
  compact?: boolean;
  showActions?: boolean;
}

/**
 * Task Card Component Emits
 */
export interface ITaskCardEmits {
  (e: 'edit', task: ITask): void;
  (e: 'delete', taskId: string): void;
  (e: 'statusChange', taskId: string, newStatus: TaskStatus): void;
  (e: 'click', task: ITask): void;
}

/**
 * Task Form Component Props
 */
export interface ITaskFormProps {
  task?: ITask;
  mode: 'create' | 'edit';
  disabled?: boolean;
}

/**
 * Task Form Component Emits
 */
export interface ITaskFormEmits {
  (e: 'submit', data: { title: string; description: string; status: TaskStatus }): void;
  (e: 'cancel'): void;
}

/**
 * Task Form Data
 */
export interface ITaskFormData {
  title: string;
  description: string;
  status: TaskStatus;
}

/**
 * Task List Component Props
 */
export interface ITaskListProps {
  tasks: ITask[];
  loading?: boolean;
  emptyMessage?: string;
}

/**
 * Task List Component Emits
 */
export interface ITaskListEmits {
  (e: 'taskClick', task: ITask): void;
  (e: 'taskEdit', task: ITask): void;
  (e: 'taskDelete', taskId: string): void;
}

/**
 * Status Badge Component Props
 */
export interface IStatusBadgeProps {
  status: TaskStatus;
  size?: 'small' | 'medium' | 'large';
}

/**
 * Loading Spinner Component Props
 */
export interface ILoadingSpinnerProps {
  size?: 'small' | 'medium' | 'large';
  message?: string;
}

/**
 * Error Alert Component Props
 */
export interface IErrorAlertProps {
  error: string | null;
  dismissible?: boolean;
}

/**
 * Error Alert Component Emits
 */
export interface IErrorAlertEmits {
  (e: 'dismiss'): void;
}

/**
 * Confirmation Dialog Props
 */
export interface IConfirmationDialogProps {
  visible: boolean;
  title: string;
  message: string;
  confirmText?: string;
  cancelText?: string;
  danger?: boolean;
}

/**
 * Confirmation Dialog Emits
 */
export interface IConfirmationDialogEmits {
  (e: 'confirm'): void;
  (e: 'cancel'): void;
}
