package br.com.jtech.tasklist.application.core.domains;

import br.com.jtech.tasklist.adapters.input.protocols.TaskRequest;
import br.com.jtech.tasklist.adapters.output.repositories.entities.TaskEntity;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    private String id;
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static List<Task> of(List<TaskEntity> entities) {
        return entities.stream().map(Task::of).toList();
    }

    public TaskEntity toEntity() {
        return TaskEntity.builder()
            .id(id != null ? UUID.fromString(id) : null)
            .title(title)
            .description(description)
            .status(status)
            .createdAt(createdAt)
            .updatedAt(updatedAt)
            .build();
    }

    public static Task of(TaskEntity entity) {
        return Task.builder()
            .id(entity.getId().toString())
            .title(entity.getTitle())
            .description(entity.getDescription())
            .status(entity.getStatus())
            .createdAt(entity.getCreatedAt())
            .updatedAt(entity.getUpdatedAt())
            .build();
    }

    public static Task of(TaskRequest request) {
        return Task.builder()
            .id(request.getId())
            .title(request.getTitle())
            .description(request.getDescription())
            .status(request.getStatus() != null ? request.getStatus() : TaskStatus.PENDING)
            .build();
    }

    public void update(TaskRequest request) {
        if (request.getTitle() != null) {
            this.title = request.getTitle();
        }
        if (request.getDescription() != null) {
            this.description = request.getDescription();
        }
        if (request.getStatus() != null) {
            this.status = request.getStatus();
        }
        this.updatedAt = LocalDateTime.now();
    }
}
