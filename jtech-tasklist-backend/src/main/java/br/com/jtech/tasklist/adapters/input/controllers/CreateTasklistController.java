
/*
*  @(#)TasklistController.java
*
*  Copyright (c) J-Tech Solucoes em Informatica.
*  All Rights Reserved.
*
*  This software is the confidential and proprietary information of J-Tech.
*  ("Confidential Information"). You shall not disclose such Confidential
*  Information and shall use it only in accordance with the terms of the
*  license agreement you entered into with J-Tech.
*
*/
package br.com.jtech.tasklist.adapters.input.controllers;

import br.com.jtech.tasklist.adapters.input.protocols.TasklistRequest;
import br.com.jtech.tasklist.adapters.input.protocols.TasklistResponse;
import br.com.jtech.tasklist.application.core.domains.Tasklist;
import br.com.jtech.tasklist.application.core.usecases.CreateTasklistUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
* class TasklistController
* 
* user angelo.vicente
*/
@RestController
@RequestMapping("/api/v1/tasklists")
@RequiredArgsConstructor
public class CreateTasklistController {

    private final CreateTasklistUseCase createTasklistUseCase;

    @PostMapping
    public ResponseEntity<TasklistResponse> create(@Valid @RequestBody TasklistRequest request) {
        Tasklist tasklist = Tasklist.of(request);
        Tasklist created = createTasklistUseCase.create(tasklist);
        return ResponseEntity.status(201).body(TasklistResponse.of(created));
    }

    @GetMapping
    public ResponseEntity<List<TasklistResponse>> findAll() {
        List<Tasklist> tasklists = createTasklistUseCase.findAll();
        return ResponseEntity.ok(TasklistResponse.of(tasklists));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TasklistResponse> findById(@PathVariable String id) {
        Tasklist tasklist = createTasklistUseCase.findById(id);
        return ResponseEntity.ok(TasklistResponse.of(tasklist));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TasklistResponse> update(
        @PathVariable String id,
        @Valid @RequestBody TasklistRequest request
    ) {
        Tasklist tasklist = Tasklist.of(request);
        Tasklist updated = createTasklistUseCase.update(id, tasklist);
        return ResponseEntity.ok(TasklistResponse.of(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        createTasklistUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}