package br.com.jtech.tasklist.application.core.usecases;

import br.com.jtech.tasklist.adapters.output.repositories.TaskRepository;
import br.com.jtech.tasklist.adapters.output.repositories.entities.TaskEntity;
import br.com.jtech.tasklist.application.core.domains.Task;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    @Transactional
    public Task create(Task task) {
        TaskEntity entity = task.toEntity();
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        TaskEntity saved = taskRepository.save(entity);
        return Task.of(saved);
    }

    @Transactional(readOnly = true)
    public List<Task> findAll() {
        List<TaskEntity> entities = taskRepository.findAll();
        return Task.of(entities);
    }

    @Transactional(readOnly = true)
    public Task findById(String id) {
        TaskEntity entity = taskRepository.findById(UUID.fromString(id))
            .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        return Task.of(entity);
    }

    @Transactional
    public Task update(String id, Task task) {
        TaskEntity entity = taskRepository.findById(UUID.fromString(id))
            .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        
        if (task.getTitle() != null) {
            entity.setTitle(task.getTitle());
        }
        if (task.getDescription() != null) {
            entity.setDescription(task.getDescription());
        }
        if (task.getStatus() != null) {
            entity.setStatus(task.getStatus());
        }
        entity.setUpdatedAt(LocalDateTime.now());
        
        TaskEntity updated = taskRepository.save(entity);
        return Task.of(updated);
    }

    @Transactional
    public void delete(String id) {
        if (!taskRepository.existsById(UUID.fromString(id))) {
            throw new RuntimeException("Task not found with id: " + id);
        }
        taskRepository.deleteById(UUID.fromString(id));
    }
}
