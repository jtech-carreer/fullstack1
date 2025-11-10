<template>
  <div class="task-card">
    <div class="card-header">
      <span :class="['status-badge', statusClass]">{{ statusLabel }}</span>
      <div class="actions">
        <button @click="$emit('edit', task)" class="btn-icon" title="Editar">
          ✏️
        </button>
        <button @click="$emit('delete', task)" class="btn-icon" title="Excluir">
          🗑️
        </button>
      </div>
    </div>

    <h3 class="task-title">{{ task.title }}</h3>
    <p class="task-description">{{ task.description }}</p>

    <div class="card-footer">
      <div class="task-dates">
        <small>Criado: {{ formatDate(task.createdAt) }}</small>
      </div>
      <select 
        :value="task.status" 
        @change="handleStatusChange"
        class="status-select"
      >
        <option value="PENDING">Pendente</option>
        <option value="IN_PROGRESS">Em Progresso</option>
        <option value="COMPLETED">Concluída</option>
        <option value="CANCELLED">Cancelada</option>
      </select>
    </div>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue';
import type { ITask, TaskStatus } from '@/types';
import { formatDate } from '@/utils';

const props = defineProps<{
  task: ITask;
}>();

const emit = defineEmits<{
  edit: [task: ITask];
  delete: [task: ITask];
  statusChange: [taskId: string, status: TaskStatus];
}>();

const statusClass = computed(() => {
  const classes: Record<TaskStatus, string> = {
    PENDING: 'status-pending',
    IN_PROGRESS: 'status-progress',
    COMPLETED: 'status-completed',
    CANCELLED: 'status-cancelled'
  };
  return classes[props.task.status];
});

const statusLabel = computed(() => {
  const labels: Record<TaskStatus, string> = {
    PENDING: 'Pendente',
    IN_PROGRESS: 'Em Progresso',
    COMPLETED: 'Concluída',
    CANCELLED: 'Cancelada'
  };
  return labels[props.task.status];
});

const handleStatusChange = (event: Event) => {
  const target = event.target as HTMLSelectElement;
  emit('statusChange', props.task.id, target.value as TaskStatus);
};
</script>

<style scoped>
.task-card {
  background: white;
  border: 1px solid #e2e8f0;
  border-radius: 0.75rem;
  padding: 1.5rem;
  transition: all 0.2s;
}

.task-card:hover {
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1);
  transform: translateY(-2px);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1rem;
}

.status-badge {
  padding: 0.25rem 0.75rem;
  border-radius: 1rem;
  font-size: 0.875rem;
  font-weight: 600;
}

.status-pending {
  background: #fef3c7;
  color: #92400e;
}

.status-progress {
  background: #dbeafe;
  color: #1e40af;
}

.status-completed {
  background: #d1fae5;
  color: #065f46;
}

.status-cancelled {
  background: #fee2e2;
  color: #991b1b;
}

.actions {
  display: flex;
  gap: 0.5rem;
}

.btn-icon {
  background: none;
  border: none;
  cursor: pointer;
  font-size: 1.25rem;
  padding: 0.25rem;
  opacity: 0.7;
  transition: opacity 0.2s;
}

.btn-icon:hover {
  opacity: 1;
}

.task-title {
  font-size: 1.25rem;
  font-weight: 700;
  color: #1a202c;
  margin-bottom: 0.5rem;
}

.task-description {
  color: #64748b;
  line-height: 1.6;
  margin-bottom: 1rem;
}

.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 1rem;
  border-top: 1px solid #e2e8f0;
}

.task-dates small {
  color: #94a3b8;
  font-size: 0.75rem;
}

.status-select {
  padding: 0.375rem 0.75rem;
  border: 1px solid #cbd5e1;
  border-radius: 0.375rem;
  background: white;
  cursor: pointer;
  font-size: 0.875rem;
  font-weight: 500;
}

.status-select:focus {
  outline: none;
  border-color: #3b82f6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}
</style>
