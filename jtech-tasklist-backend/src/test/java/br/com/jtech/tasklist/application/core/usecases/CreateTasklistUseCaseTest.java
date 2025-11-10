package br.com.jtech.tasklist.application.core.usecases;

import br.com.jtech.tasklist.adapters.output.repositories.TasklistRepository;
import br.com.jtech.tasklist.adapters.output.repositories.entities.TasklistEntity;
import br.com.jtech.tasklist.application.core.domains.Tasklist;
import br.com.jtech.tasklist.application.core.domains.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para CreateTasklistUseCase
 * 
 * @author mateus
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("CreateTasklistUseCase - Testes Unitários")
class CreateTasklistUseCaseTest {

    @Mock
    private TasklistRepository tasklistRepository;

    @InjectMocks
    private CreateTasklistUseCase createTasklistUseCase;

    private TasklistEntity tasklistEntity;
    private Tasklist tasklist;
    private UUID testId;

    @BeforeEach
    void setUp() {
        testId = UUID.randomUUID();
        
        tasklistEntity = TasklistEntity.builder()
            .id(testId)
            .title("Test Task")
            .description("Test Description")
            .status(TaskStatus.PENDING)
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();

        tasklist = Tasklist.builder()
            .id(testId.toString())
            .title("Test Task")
            .description("Test Description")
            .status(TaskStatus.PENDING)
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();
    }

    @Test
    @DisplayName("Deve criar uma nova tarefa com sucesso")
    void shouldCreateTasklistSuccessfully() {
        // Arrange
        when(tasklistRepository.save(any(TasklistEntity.class))).thenReturn(tasklistEntity);

        // Act
        Tasklist result = createTasklistUseCase.create(tasklist);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(testId.toString());
        assertThat(result.getTitle()).isEqualTo("Test Task");
        assertThat(result.getDescription()).isEqualTo("Test Description");
        assertThat(result.getStatus()).isEqualTo(TaskStatus.PENDING);

        // Verify
        ArgumentCaptor<TasklistEntity> captor = ArgumentCaptor.forClass(TasklistEntity.class);
        verify(tasklistRepository, times(1)).save(captor.capture());
        
        TasklistEntity savedEntity = captor.getValue();
        assertThat(savedEntity.getTitle()).isEqualTo("Test Task");
        assertThat(savedEntity.getCreatedAt()).isNotNull();
        assertThat(savedEntity.getUpdatedAt()).isNotNull();
    }

    @Test
    @DisplayName("Deve listar todas as tarefas")
    void shouldFindAllTasklists() {
        // Arrange
        TasklistEntity entity2 = TasklistEntity.builder()
            .id(UUID.randomUUID())
            .title("Task 2")
            .description("Description 2")
            .status(TaskStatus.IN_PROGRESS)
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();

        when(tasklistRepository.findAll()).thenReturn(Arrays.asList(tasklistEntity, entity2));

        // Act
        List<Tasklist> results = createTasklistUseCase.findAll();

        // Assert
        assertThat(results).isNotNull();
        assertThat(results).hasSize(2);
        assertThat(results.get(0).getTitle()).isEqualTo("Test Task");
        assertThat(results.get(1).getTitle()).isEqualTo("Task 2");
        assertThat(results.get(1).getStatus()).isEqualTo(TaskStatus.IN_PROGRESS);

        // Verify
        verify(tasklistRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve buscar tarefa por ID com sucesso")
    void shouldFindTasklistByIdSuccessfully() {
        // Arrange
        when(tasklistRepository.findById(testId)).thenReturn(Optional.of(tasklistEntity));

        // Act
        Tasklist result = createTasklistUseCase.findById(testId.toString());

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(testId.toString());
        assertThat(result.getTitle()).isEqualTo("Test Task");

        // Verify
        verify(tasklistRepository, times(1)).findById(testId);
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar tarefa inexistente")
    void shouldThrowExceptionWhenTasklistNotFound() {
        // Arrange
        UUID nonExistentId = UUID.randomUUID();
        when(tasklistRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> createTasklistUseCase.findById(nonExistentId.toString()))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("Tasklist not found with id: " + nonExistentId);

        // Verify
        verify(tasklistRepository, times(1)).findById(nonExistentId);
    }

    @Test
    @DisplayName("Deve atualizar tarefa com sucesso")
    void shouldUpdateTasklistSuccessfully() {
        // Arrange
        Tasklist updatedTasklist = Tasklist.builder()
            .title("Updated Title")
            .description("Updated Description")
            .status(TaskStatus.COMPLETED)
            .build();

        TasklistEntity updatedEntity = TasklistEntity.builder()
            .id(testId)
            .title("Updated Title")
            .description("Updated Description")
            .status(TaskStatus.COMPLETED)
            .createdAt(tasklistEntity.getCreatedAt())
            .updatedAt(LocalDateTime.now())
            .build();

        when(tasklistRepository.findById(testId)).thenReturn(Optional.of(tasklistEntity));
        when(tasklistRepository.save(any(TasklistEntity.class))).thenReturn(updatedEntity);

        // Act
        Tasklist result = createTasklistUseCase.update(testId.toString(), updatedTasklist);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Updated Title");
        assertThat(result.getDescription()).isEqualTo("Updated Description");
        assertThat(result.getStatus()).isEqualTo(TaskStatus.COMPLETED);

        // Verify
        verify(tasklistRepository, times(1)).findById(testId);
        verify(tasklistRepository, times(1)).save(any(TasklistEntity.class));
    }

    @Test
    @DisplayName("Deve atualizar apenas os campos fornecidos")
    void shouldUpdateOnlyProvidedFields() {
        // Arrange
        Tasklist partialUpdate = Tasklist.builder()
            .title("Only Title Updated")
            .build();

        when(tasklistRepository.findById(testId)).thenReturn(Optional.of(tasklistEntity));
        when(tasklistRepository.save(any(TasklistEntity.class))).thenReturn(tasklistEntity);

        // Act
        createTasklistUseCase.update(testId.toString(), partialUpdate);

        // Assert & Verify
        ArgumentCaptor<TasklistEntity> captor = ArgumentCaptor.forClass(TasklistEntity.class);
        verify(tasklistRepository).save(captor.capture());
        
        TasklistEntity savedEntity = captor.getValue();
        assertThat(savedEntity.getTitle()).isEqualTo("Only Title Updated");
        assertThat(savedEntity.getDescription()).isEqualTo("Test Description"); // Não mudou
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar tarefa inexistente")
    void shouldThrowExceptionWhenUpdatingNonExistentTasklist() {
        // Arrange
        UUID nonExistentId = UUID.randomUUID();
        when(tasklistRepository.findById(nonExistentId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> createTasklistUseCase.update(nonExistentId.toString(), tasklist))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("Tasklist not found with id: " + nonExistentId);

        // Verify
        verify(tasklistRepository, times(1)).findById(nonExistentId);
        verify(tasklistRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve deletar tarefa com sucesso")
    void shouldDeleteTasklistSuccessfully() {
        // Arrange
        when(tasklistRepository.existsById(testId)).thenReturn(true);
        doNothing().when(tasklistRepository).deleteById(testId);

        // Act
        createTasklistUseCase.delete(testId.toString());

        // Verify
        verify(tasklistRepository, times(1)).existsById(testId);
        verify(tasklistRepository, times(1)).deleteById(testId);
    }

    @Test
    @DisplayName("Deve lançar exceção ao deletar tarefa inexistente")
    void shouldThrowExceptionWhenDeletingNonExistentTasklist() {
        // Arrange
        UUID nonExistentId = UUID.randomUUID();
        when(tasklistRepository.existsById(nonExistentId)).thenReturn(false);

        // Act & Assert
        assertThatThrownBy(() -> createTasklistUseCase.delete(nonExistentId.toString()))
            .isInstanceOf(RuntimeException.class)
            .hasMessageContaining("Tasklist not found with id: " + nonExistentId);

        // Verify
        verify(tasklistRepository, times(1)).existsById(nonExistentId);
        verify(tasklistRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("Deve criar tarefa com status PENDING por padrão")
    void shouldCreateTasklistWithDefaultPendingStatus() {
        // Arrange
        Tasklist tasklistWithoutStatus = Tasklist.builder()
            .title("Task Without Status")
            .description("Description")
            .build();

        TasklistEntity entityWithPendingStatus = TasklistEntity.builder()
            .id(testId)
            .title("Task Without Status")
            .description("Description")
            .status(TaskStatus.PENDING)
            .createdAt(LocalDateTime.now())
            .updatedAt(LocalDateTime.now())
            .build();

        when(tasklistRepository.save(any(TasklistEntity.class))).thenReturn(entityWithPendingStatus);

        // Act
        Tasklist result = createTasklistUseCase.create(tasklistWithoutStatus);

        // Assert
        assertThat(result.getStatus()).isEqualTo(TaskStatus.PENDING);
    }
}
