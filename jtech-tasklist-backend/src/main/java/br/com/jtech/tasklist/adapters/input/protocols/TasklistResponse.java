/*
*  @(#)TasklistResponse.java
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
package br.com.jtech.tasklist.adapters.input.protocols;

import br.com.jtech.tasklist.application.core.domains.Tasklist;
import br.com.jtech.tasklist.application.core.domains.TaskStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
* class TasklistResponse 
* 
* user angelo.vicente 
*/
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class TasklistResponse implements Serializable {

    private String id;
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static TasklistResponse of(Tasklist tasklist) {
        return TasklistResponse.builder()
            .id(tasklist.getId())
            .title(tasklist.getTitle())
            .description(tasklist.getDescription())
            .status(tasklist.getStatus())
            .createdAt(tasklist.getCreatedAt())
            .updatedAt(tasklist.getUpdatedAt())
            .build();
    }

    public static List<TasklistResponse> of(List<Tasklist> tasklists) {
        return tasklists.stream().map(TasklistResponse::of).toList();
    }
}