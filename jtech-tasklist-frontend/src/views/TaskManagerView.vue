<template>
  <div class="task-manager">
    <header class="header">
      <h1>Gerenciamento de Tarefas</h1>
      <button @click="showCreateModal = true" class="btn-primary">
        + Nova Tarefa
      </button>
    </header>

    <!-- Filtros -->
    <div class="filters">
      <button 
        v-for="status in statusFilters" 
        :key="status.value"
        @click="currentFilter = status.value"
        :class="['filter-btn', { active: currentFilter === status.value }]"
      >
        {{ status.label }} ({{ getTaskCountByStatus(status.value) }})
      </button>
    </div>

    <!-- Loading -->
    <div v-if="loading" class="loading">
      <div class="spinner"></div>
      <p>Carregando tarefas...</p>
    </div>

    <!-- Error -->
    <div v-else-if="error" class="error-alert">
      <p>❌ {{ error }}</p>
      <button @click="loadTasks" class="btn-secondary">Tentar Novamente</button>
    </div>

    <!-- Lista de Tarefas -->
    <div v-else-if="filteredTasks.length > 0" class="tasks-grid">
      <TaskCard
        v-for="task in filteredTasks"
        :key="task.id"
        :task="task"
        @edit="editTask"
        @delete="deleteTaskHandler"
        @status-change="updateTaskStatus"
      />
    </div>

    <!-- Empty State -->
    <div v-else class="empty-state">
      <p>📋 Nenhuma tarefa {{ currentFilter !== 'ALL' ? 'neste status' : 'encontrada' }}</p>
      <button @click="showCreateModal = true" class="btn-primary">
        Criar primeira tarefa
      </button>
    </div>

    <!-- Modal Criar/Editar -->
    <TaskModal
      v-if="showCreateModal || showEditModal"
      :task="selectedTask"
      :mode="showEditModal ? 'edit' : 'create'"
      @save="saveTask"
      @close="closeModals"
    />

    <!-- Modal Confirmação Delete -->
    <ConfirmModal
      v-if="showDeleteModal"
      title="Confirmar Exclusão"
      :message="`Tem certeza que deseja excluir a tarefa '${taskToDelete?.title}'?`"
      @confirm="deleteTask"
      @cancel="showDeleteModal = false"
    />
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue';
import { taskApiService } from '@/services';
import type { ITask, TaskStatus } from '@/types';
import TaskCard from '@/components/TaskCard.vue';
import TaskModal from '@/components/TaskModal.vue';
import ConfirmModal from '@/components/ConfirmModal.vue';

// State
const tasks = ref<ITask[]>([]);
const loading = ref(false);
const error = ref<string | null>(null);
const currentFilter = ref<'ALL' | TaskStatus>('ALL');
const showCreateModal = ref(false);
const showEditModal = ref(false);
const showDeleteModal = ref(false);
const selectedTask = ref<ITask | undefined>(undefined);
const taskToDelete = ref<ITask | undefined>(undefined);

// Filtros
const statusFilters = [
  { value: 'ALL' as const, label: 'Todas' },
  { value: 'PENDING' as TaskStatus, label: 'Pendentes' },
  { value: 'IN_PROGRESS' as TaskStatus, label: 'Em Progresso' },
  { value: 'COMPLETED' as TaskStatus, label: 'Concluídas' },
  { value: 'CANCELLED' as TaskStatus, label: 'Canceladas' }
];

// Computed
const filteredTasks = computed(() => {
  if (currentFilter.value === 'ALL') return tasks.value;
  return tasks.value.filter(task => task.status === currentFilter.value);
});

// Functions
const getTaskCountByStatus = (status: string): number => {
  if (status === 'ALL') return tasks.value.length;
  return tasks.value.filter(task => task.status === status).length;
};

const loadTasks = async () => {
  loading.value = true;
  error.value = null;
  try {
    tasks.value = await taskApiService.getTasks();
  } catch (err) {
    error.value = err instanceof Error ? err.message : 'Erro ao carregar tarefas';
  } finally {
    loading.value = false;
  }
};

const saveTask = async (taskData: { title: string; description: string; status: TaskStatus }) => {
  try {
    if (showEditModal.value && selectedTask.value) {
      // Update
      const updated = await taskApiService.updateTask(selectedTask.value.id, taskData);
      const index = tasks.value.findIndex(t => t.id === updated.id);
      if (index !== -1) tasks.value[index] = updated;
    } else {
      // Create
      const newTask = await taskApiService.createTask(taskData);
      tasks.value.unshift(newTask);
    }
    closeModals();
  } catch (err) {
    error.value = err instanceof Error ? err.message : 'Erro ao salvar tarefa';
  }
};

const editTask = (task: ITask) => {
  selectedTask.value = task;
  showEditModal.value = true;
};

const deleteTaskHandler = (task: ITask) => {
  taskToDelete.value = task;
  showDeleteModal.value = true;
};

const confirmDelete = (task: ITask) => {
  taskToDelete.value = task;
  showDeleteModal.value = true;
};

const deleteTask = async () => {
  if (!taskToDelete.value) return;
  try {
    await taskApiService.deleteTask(taskToDelete.value.id);
    tasks.value = tasks.value.filter(t => t.id !== taskToDelete.value!.id);
    showDeleteModal.value = false;
    taskToDelete.value = undefined;
  } catch (err) {
    error.value = err instanceof Error ? err.message : 'Erro ao excluir tarefa';
  }
};

const updateTaskStatus = async (taskId: string, newStatus: TaskStatus) => {
  try {
    const updated = await taskApiService.updateTask(taskId, { status: newStatus });
    const index = tasks.value.findIndex(t => t.id === taskId);
    if (index !== -1) tasks.value[index] = updated;
  } catch (err) {
    error.value = err instanceof Error ? err.message : 'Erro ao atualizar status';
  }
};

const closeModals = () => {
  showCreateModal.value = false;
  showEditModal.value = false;
  selectedTask.value = undefined;
};

// Lifecycle
onMounted(() => {
  loadTasks();
});
</script>

<style scoped>
.task-manager {
  max-width: 1200px;
  margin: 0 auto;
  padding: 2rem;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 2rem;
}

.header h1 {
  font-size: 2rem;
  font-weight: 700;
  color: #1a202c;
}

.filters {
  display: flex;
  gap: 0.5rem;
  margin-bottom: 2rem;
  flex-wrap: wrap;
}

.filter-btn {
  padding: 0.5rem 1rem;
  border: 2px solid #e2e8f0;
  background: white;
  border-radius: 0.5rem;
  cursor: pointer;
  font-weight: 500;
  transition: all 0.2s;
}

.filter-btn:hover {
  border-color: #3b82f6;
  background: #eff6ff;
}

.filter-btn.active {
  border-color: #3b82f6;
  background: #3b82f6;
  color: white;
}

.tasks-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 1.5rem;
}

.loading {
  text-align: center;
  padding: 3rem;
}

.spinner {
  width: 50px;
  height: 50px;
  border: 4px solid #e2e8f0;
  border-top-color: #3b82f6;
  border-radius: 50%;
  animation: spin 1s linear infinite;
  margin: 0 auto 1rem;
}

@keyframes spin {
  to { transform: rotate(360deg); }
}

.error-alert {
  background: #fee;
  border: 1px solid #fcc;
  padding: 1.5rem;
  border-radius: 0.5rem;
  text-align: center;
}

.error-alert p {
  color: #c00;
  margin-bottom: 1rem;
}

.empty-state {
  text-align: center;
  padding: 4rem 2rem;
  color: #64748b;
}

.empty-state p {
  font-size: 1.25rem;
  margin-bottom: 1.5rem;
}

.btn-primary {
  padding: 0.75rem 1.5rem;
  background: #3b82f6;
  color: white;
  border: none;
  border-radius: 0.5rem;
  font-weight: 600;
  cursor: pointer;
  transition: background 0.2s;
}

.btn-primary:hover {
  background: #2563eb;
}

.btn-secondary {
  padding: 0.75rem 1.5rem;
  background: white;
  color: #3b82f6;
  border: 2px solid #3b82f6;
  border-radius: 0.5rem;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.2s;
}

.btn-secondary:hover {
  background: #eff6ff;
}
</style>
