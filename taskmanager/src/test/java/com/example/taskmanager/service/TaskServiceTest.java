package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {
    
    @Mock
    private TaskRepository taskRepository;
    
    @InjectMocks
    private TaskService taskService;
    
    @Test
    void createTask_ValidRequest_Success() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Test Task");
        request.setDescription("Test Description");
        request.setDueDate(LocalDateTime.now().plusDays(1));
        
        Task savedTask = new Task();
        savedTask.setId(1L);
        savedTask.setTitle("Test Task");
        
        when(taskRepository.save(any(Task.class))).thenReturn(savedTask);
        
        var result = taskService.createTask(request);
        
        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(taskRepository, times(1)).save(any(Task.class));
    }
    
    @Test
    void toggleTaskCompletion_TaskExists_TogglesStatus() {
        Task task = new Task();
        task.setId(1L);
        task.setTitle("Test Task");
        task.setCompleted(false);
        
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(any(Task.class))).thenReturn(task);
        
        var result = taskService.toggleTaskCompletion(1L);
        
        assertTrue(result.isCompleted());
        verify(taskRepository, times(1)).save(task);
    }
}