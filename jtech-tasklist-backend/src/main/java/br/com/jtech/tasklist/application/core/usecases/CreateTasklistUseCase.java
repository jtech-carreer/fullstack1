/*
*  @(#)TasklistUseCase.java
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
package br.com.jtech.tasklist.application.core.usecases;


import br.com.jtech.tasklist.adapters.output.repositories.TasklistRepository;
import br.com.jtech.tasklist.adapters.output.repositories.entities.TasklistEntity;
import br.com.jtech.tasklist.application.core.domains.Tasklist;
import br.com.jtech.tasklist.application.ports.input.CreateTasklistInputGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
* class TasklistUseCase  
* 
* user angelo.vicente  
*/
@Service
@RequiredArgsConstructor
public class CreateTasklistUseCase implements CreateTasklistInputGateway {

    private final TasklistRepository tasklistRepository;

    @Override
    @Transactional
    public Tasklist create(Tasklist tasklist) {
        TasklistEntity entity = tasklist.toEntity();
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        TasklistEntity saved = tasklistRepository.save(entity);
        return Tasklist.of(saved);
    }

    @Transactional(readOnly = true)
    public List<Tasklist> findAll() {
        List<TasklistEntity> entities = tasklistRepository.findAll();
        return Tasklist.of(entities);
    }

    @Transactional(readOnly = true)
    public Tasklist findById(String id) {
        TasklistEntity entity = tasklistRepository.findById(UUID.fromString(id))
            .orElseThrow(() -> new RuntimeException("Tasklist not found with id: " + id));
        return Tasklist.of(entity);
    }

    @Transactional
    public Tasklist update(String id, Tasklist tasklist) {
        TasklistEntity entity = tasklistRepository.findById(UUID.fromString(id))
            .orElseThrow(() -> new RuntimeException("Tasklist not found with id: " + id));
        
        if (tasklist.getTitle() != null) {
            entity.setTitle(tasklist.getTitle());
        }
        if (tasklist.getDescription() != null) {
            entity.setDescription(tasklist.getDescription());
        }
        if (tasklist.getStatus() != null) {
            entity.setStatus(tasklist.getStatus());
        }
        entity.setUpdatedAt(LocalDateTime.now());
        
        TasklistEntity updated = tasklistRepository.save(entity);
        return Tasklist.of(updated);
    }

    @Transactional
    public void delete(String id) {
        if (!tasklistRepository.existsById(UUID.fromString(id))) {
            throw new RuntimeException("Tasklist not found with id: " + id);
        }
        tasklistRepository.deleteById(UUID.fromString(id));
    }
}