package br.com.jtech.tasklist.adapters.input.controllers;

import br.com.jtech.tasklist.adapters.input.protocols.TaskRequest;
import br.com.jtech.tasklist.adapters.input.protocols.TaskResponse;
import br.com.jtech.tasklist.application.core.domains.Task;
import br.com.jtech.tasklist.application.core.usecases.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponse> create(@Valid @RequestBody TaskRequest request) {
        Task task = Task.of(request);
        Task created = taskService.create(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(TaskResponse.of(created));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> findAll() {
        List<Task> tasks = taskService.findAll();
        return ResponseEntity.ok(TaskResponse.of(tasks));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> findById(@PathVariable String id) {
        Task task = taskService.findById(id);
        return ResponseEntity.ok(TaskResponse.of(task));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(
        @PathVariable String id,
        @Valid @RequestBody TaskRequest request
    ) {
        Task task = Task.of(request);
        Task updated = taskService.update(id, task);
        return ResponseEntity.ok(TaskResponse.of(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
