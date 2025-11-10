import { TaskStatus } from '@/types';

/**
 * Validation Rules
 */

/**
 * Validate task title
 */
export function validateTitle(title: string): { valid: boolean; error?: string } {
  if (!title || title.trim().length === 0) {
    return { valid: false, error: 'Título é obrigatório' };
  }

  if (title.length > 255) {
    return { valid: false, error: 'Título deve ter no máximo 255 caracteres' };
  }

  return { valid: true };
}

/**
 * Validate task description
 */
export function validateDescription(description: string): { valid: boolean; error?: string } {
  if (description && description.length > 5000) {
    return { valid: false, error: 'Descrição deve ter no máximo 5000 caracteres' };
  }

  return { valid: true };
}

/**
 * Validate task status
 */
export function validateStatus(status: TaskStatus): { valid: boolean; error?: string } {
  const validStatuses = [
    TaskStatus.PENDING,
    TaskStatus.IN_PROGRESS,
    TaskStatus.COMPLETED,
    TaskStatus.CANCELLED
  ];

  if (!validStatuses.includes(status)) {
    return { valid: false, error: 'Status inválido' };
  }

  return { valid: true };
}

/**
 * Validate complete task data
 */
export function validateTaskData(data: {
  title: string;
  description?: string;
  status: TaskStatus;
}): { valid: boolean; errors: Record<string, string> } {
  const errors: Record<string, string> = {};

  const titleValidation = validateTitle(data.title);
  if (!titleValidation.valid) {
    errors.title = titleValidation.error!;
  }

  if (data.description) {
    const descValidation = validateDescription(data.description);
    if (!descValidation.valid) {
      errors.description = descValidation.error!;
    }
  }

  const statusValidation = validateStatus(data.status);
  if (!statusValidation.valid) {
    errors.status = statusValidation.error!;
  }

  return {
    valid: Object.keys(errors).length === 0,
    errors
  };
}

/**
 * Sanitize HTML to prevent XSS
 */
export function sanitizeHtml(html: string): string {
  const temp = document.createElement('div');
  temp.textContent = html;
  return temp.innerHTML;
}

/**
 * Validate URL format
 */
export function isValidUrl(url: string): boolean {
  try {
    new URL(url);
    return true;
  } catch {
    return false;
  }
}
