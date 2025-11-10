package br.com.jtech.tasklist.adapters.input.controllers;

import br.com.jtech.tasklist.application.core.domains.Tasklist;
import br.com.jtech.tasklist.application.core.domains.TaskStatus;
import br.com.jtech.tasklist.application.core.usecases.CreateTasklistUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes unitários para CreateTasklistController
 * 
 * @author mateus
 */
@WebMvcTest(CreateTasklistController.class)
@DisplayName("CreateTasklistController - Testes de Integração")
class CreateTasklistControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CreateTasklistUseCase createTasklistUseCase;

    private Tasklist tasklist;
    private String testId;

    @BeforeEach
    void setUp() {
        testId = UUID.randomUUID().toString();
        
        tasklist = Tasklist.builder()
            .id(testId)
            .title("Test Task")
            .description("Test Description")
            .status(TaskStatus.PENDING)
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();
    }

    @Test
    @DisplayName("POST /tasks - Deve criar uma nova tarefa com sucesso")
    void shouldCreateTasklistSuccessfully() throws Exception {
        // Arrange
        when(createTasklistUseCase.create(any(Tasklist.class))).thenReturn(tasklist);

        String requestBody = """
            {
                "title": "Test Task",
                "description": "Test Description",
                "status": "PENDING"
            }
            """;

        // Act & Assert
        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andDo(print())
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(testId))
            .andExpect(jsonPath("$.title").value("Test Task"))
            .andExpect(jsonPath("$.description").value("Test Description"))
            .andExpect(jsonPath("$.status").value("PENDING"))
            .andExpect(jsonPath("$.createdAt").exists())
            .andExpect(jsonPath("$.updatedAt").exists());

        // Verify
        verify(createTasklistUseCase, times(1)).create(any(Tasklist.class));
    }

    @Test
    @DisplayName("POST /tasks - Deve retornar 400 quando título estiver vazio")
    void shouldReturn400WhenTitleIsEmpty() throws Exception {
        // Arrange
        String requestBody = """
            {
                "title": "",
                "description": "Test Description"
            }
            """;

        // Act & Assert
        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andDo(print())
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.message").value("Error on request"));

        // Verify
        verify(createTasklistUseCase, never()).create(any());
    }

    @Test
    @DisplayName("POST /tasks - Deve retornar 400 quando título exceder 255 caracteres")
    void shouldReturn400WhenTitleExceedsMaxLength() throws Exception {
        // Arrange
        String longTitle = "a".repeat(256);
        String requestBody = String.format("""
            {
                "title": "%s",
                "description": "Test Description"
            }
            """, longTitle);

        // Act & Assert
        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andDo(print())
            .andExpect(status().isBadRequest());

        // Verify
        verify(createTasklistUseCase, never()).create(any());
    }

    @Test
    @DisplayName("POST /tasks - Deve criar tarefa sem descrição")
    void shouldCreateTasklistWithoutDescription() throws Exception {
        // Arrange
        Tasklist tasklistWithoutDesc = Tasklist.builder()
            .id(testId)
            .title("Only Title")
            .status(TaskStatus.PENDING)
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();

        when(createTasklistUseCase.create(any(Tasklist.class))).thenReturn(tasklistWithoutDesc);

        String requestBody = """
            {
                "title": "Only Title"
            }
            """;

        // Act & Assert
        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andDo(print())
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title").value("Only Title"))
            .andExpect(jsonPath("$.description").doesNotExist());

        // Verify
        verify(createTasklistUseCase, times(1)).create(any(Tasklist.class));
    }

    @Test
    @DisplayName("GET /tasks - Deve listar todas as tarefas")
    void shouldListAllTasklists() throws Exception {
        // Arrange
        Tasklist task2 = Tasklist.builder()
            .id(UUID.randomUUID().toString())
            .title("Task 2")
            .description("Description 2")
            .status(TaskStatus.IN_PROGRESS)
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();

        List<Tasklist> tasklists = Arrays.asList(tasklist, task2);
        when(createTasklistUseCase.findAll()).thenReturn(tasklists);

        // Act & Assert
        mockMvc.perform(get("/tasks"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)))
            .andExpect(jsonPath("$[0].title").value("Test Task"))
            .andExpect(jsonPath("$[0].status").value("PENDING"))
            .andExpect(jsonPath("$[1].title").value("Task 2"))
            .andExpect(jsonPath("$[1].status").value("IN_PROGRESS"));

        // Verify
        verify(createTasklistUseCase, times(1)).findAll();
    }

    @Test
    @DisplayName("GET /tasks - Deve retornar lista vazia quando não houver tarefas")
    void shouldReturnEmptyListWhenNoTasklists() throws Exception {
        // Arrange
        when(createTasklistUseCase.findAll()).thenReturn(List.of());

        // Act & Assert
        mockMvc.perform(get("/tasks"))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(0)));

        // Verify
        verify(createTasklistUseCase, times(1)).findAll();
    }

    @Test
    @DisplayName("GET /tasks/{id} - Deve buscar tarefa por ID com sucesso")
    void shouldFindTasklistByIdSuccessfully() throws Exception {
        // Arrange
        when(createTasklistUseCase.findById(testId)).thenReturn(tasklist);

        // Act & Assert
        mockMvc.perform(get("/tasks/{id}", testId))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(testId))
            .andExpect(jsonPath("$.title").value("Test Task"))
            .andExpect(jsonPath("$.description").value("Test Description"))
            .andExpect(jsonPath("$.status").value("PENDING"));

        // Verify
        verify(createTasklistUseCase, times(1)).findById(testId);
    }

    @Test
    @DisplayName("GET /tasks/{id} - Deve retornar 500 quando tarefa não existir")
    void shouldReturn500WhenTasklistNotFound() throws Exception {
        // Arrange
        String nonExistentId = UUID.randomUUID().toString();
        when(createTasklistUseCase.findById(nonExistentId))
            .thenThrow(new RuntimeException("Tasklist not found with id: " + nonExistentId));

        // Act & Assert
        mockMvc.perform(get("/tasks/{id}", nonExistentId))
            .andDo(print())
            .andExpect(status().isInternalServerError());

        // Verify
        verify(createTasklistUseCase, times(1)).findById(nonExistentId);
    }

    @Test
    @DisplayName("PUT /tasks/{id} - Deve atualizar tarefa com sucesso")
    void shouldUpdateTasklistSuccessfully() throws Exception {
        // Arrange
        Tasklist updatedTasklist = Tasklist.builder()
            .id(testId)
            .title("Updated Title")
            .description("Updated Description")
            .status(TaskStatus.COMPLETED)
            .createdAt(tasklist.getCreatedAt())
            .updatedAt(LocalDateTime.now())
            .build();

        when(createTasklistUseCase.update(eq(testId), any(Tasklist.class))).thenReturn(updatedTasklist);

        String requestBody = """
            {
                "title": "Updated Title",
                "description": "Updated Description",
                "status": "COMPLETED"
            }
            """;

        // Act & Assert
        mockMvc.perform(put("/tasks/{id}", testId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andDo(print())
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(testId))
            .andExpect(jsonPath("$.title").value("Updated Title"))
            .andExpect(jsonPath("$.description").value("Updated Description"))
            .andExpect(jsonPath("$.status").value("COMPLETED"));

        // Verify
        verify(createTasklistUseCase, times(1)).update(eq(testId), any(Tasklist.class));
    }

    @Test
    @DisplayName("PUT /tasks/{id} - Deve retornar 400 com dados inválidos")
    void shouldReturn400WhenUpdatingWithInvalidData() throws Exception {
        // Arrange
        String requestBody = """
            {
                "title": "",
                "description": "Updated Description"
            }
            """;

        // Act & Assert
        mockMvc.perform(put("/tasks/{id}", testId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andDo(print())
            .andExpect(status().isBadRequest());

        // Verify
        verify(createTasklistUseCase, never()).update(any(), any());
    }

    @Test
    @DisplayName("DELETE /tasks/{id} - Deve deletar tarefa com sucesso")
    void shouldDeleteTasklistSuccessfully() throws Exception {
        // Arrange
        doNothing().when(createTasklistUseCase).delete(testId);

        // Act & Assert
        mockMvc.perform(delete("/tasks/{id}", testId))
            .andDo(print())
            .andExpect(status().isNoContent());

        // Verify
        verify(createTasklistUseCase, times(1)).delete(testId);
    }

    @Test
    @DisplayName("DELETE /tasks/{id} - Deve retornar 500 ao deletar tarefa inexistente")
    void shouldReturn500WhenDeletingNonExistentTasklist() throws Exception {
        // Arrange
        String nonExistentId = UUID.randomUUID().toString();
        doThrow(new RuntimeException("Tasklist not found with id: " + nonExistentId))
            .when(createTasklistUseCase).delete(nonExistentId);

        // Act & Assert
        mockMvc.perform(delete("/tasks/{id}", nonExistentId))
            .andDo(print())
            .andExpect(status().isInternalServerError());

        // Verify
        verify(createTasklistUseCase, times(1)).delete(nonExistentId);
    }

    @Test
    @DisplayName("POST /tasks - Deve aceitar todos os status válidos")
    void shouldAcceptAllValidStatuses() throws Exception {
        // Test PENDING
        when(createTasklistUseCase.create(any(Tasklist.class))).thenReturn(tasklist);

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Task\",\"status\":\"PENDING\"}"))
            .andExpect(status().isCreated());

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Task\",\"status\":\"IN_PROGRESS\"}"))
            .andExpect(status().isCreated());

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Task\",\"status\":\"COMPLETED\"}"))
            .andExpect(status().isCreated());

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"Task\",\"status\":\"CANCELLED\"}"))
            .andExpect(status().isCreated());
    }
}
