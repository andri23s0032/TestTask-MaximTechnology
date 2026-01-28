package com.example.taskmanager.controller;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.dto.TaskResponse;
import com.example.taskmanager.service.TaskService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = TaskController.class)
@AutoConfigureMockMvc
@ExtendWith(MockitoExtension.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createTask_ValidRequest_ReturnsCreated() throws Exception {
        TaskRequest request = new TaskRequest();
        request.setTitle("Test Task");
        request.setDescription("Test Description");
        request.setDueDate(LocalDateTime.now().plusDays(1));

        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("Test Task");
        response.setDescription("Test Description");
        response.setDueDate(request.getDueDate());
        response.setCreatedAt(LocalDateTime.now());
        response.setCompleted(false);

        when(taskService.createTask(any(TaskRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Test Task"))
                .andExpect(jsonPath("$.completed").value(false));

        verify(taskService, times(1)).createTask(any(TaskRequest.class));
    }

    @Test
    void getAllTasks_ReturnsListOfTasks() throws Exception {
        TaskResponse task1 = new TaskResponse();
        task1.setId(1L);
        task1.setTitle("Task 1");
        task1.setDueDate(LocalDateTime.now());

        TaskResponse task2 = new TaskResponse();
        task2.setId(2L);
        task2.setTitle("Task 2");
        task2.setDueDate(LocalDateTime.now().plusDays(1));

        List<TaskResponse> tasks = Arrays.asList(task1, task2);

        when(taskService.getAllTasks()).thenReturn(tasks);

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Task 1"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].title").value("Task 2"));

        verify(taskService, times(1)).getAllTasks();
    }

    @Test
    void getTaskById_ValidId_ReturnsTask() throws Exception {
        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("Test Task");
        response.setDueDate(LocalDateTime.now());

        when(taskService.getTaskById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/tasks/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Test Task"));

        verify(taskService, times(1)).getTaskById(1L);
    }

    @Test
    void updateTask_ValidRequest_ReturnsUpdatedTask() throws Exception {
        TaskRequest request = new TaskRequest();
        request.setTitle("Updated Task");
        request.setDescription("Updated Description");
        request.setDueDate(LocalDateTime.now().plusDays(2));

        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("Updated Task");
        response.setDescription("Updated Description");
        response.setDueDate(request.getDueDate());

        when(taskService.updateTask(eq(1L), any(TaskRequest.class))).thenReturn(response);

        mockMvc.perform(put("/api/tasks/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Updated Task"));

        verify(taskService, times(1)).updateTask(eq(1L), any(TaskRequest.class));
    }

    @Test
    void deleteTask_ValidId_ReturnsNoContent() throws Exception {
        doNothing().when(taskService).deleteTask(1L);

        mockMvc.perform(delete("/api/tasks/{id}", 1L))
                .andExpect(status().isNoContent());

        verify(taskService, times(1)).deleteTask(1L);
    }

    @Test
    void toggleTaskCompletion_ValidId_ReturnsUpdatedTask() throws Exception {
        TaskResponse response = new TaskResponse();
        response.setId(1L);
        response.setTitle("Test Task");
        response.setCompleted(true);

        when(taskService.toggleTaskCompletion(1L)).thenReturn(response);

        mockMvc.perform(patch("/api/tasks/{id}/toggle", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.completed").value(true));

        verify(taskService, times(1)).toggleTaskCompletion(1L);
    }

    @Test
    void getTasksForToday_ReturnsTasks() throws Exception {
        TaskResponse task = new TaskResponse();
        task.setId(1L);
        task.setTitle("Today's Task");
        task.setDueDate(LocalDateTime.now());

        List<TaskResponse> tasks = Arrays.asList(task);

        when(taskService.getTasksForToday()).thenReturn(tasks);

        mockMvc.perform(get("/api/tasks/today"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Today's Task"));

        verify(taskService, times(1)).getTasksForToday();
    }

    @Test
    void getTasksForWeek_ReturnsTasks() throws Exception {
        TaskResponse task = new TaskResponse();
        task.setId(1L);
        task.setTitle("Week Task");

        List<TaskResponse> tasks = Arrays.asList(task);

        when(taskService.getTasksForWeek()).thenReturn(tasks);

        mockMvc.perform(get("/api/tasks/week"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        verify(taskService, times(1)).getTasksForWeek();
    }

    @Test
    void getTasksForMonth_ReturnsTasks() throws Exception {
        TaskResponse task = new TaskResponse();
        task.setId(1L);
        task.setTitle("Month Task");

        List<TaskResponse> tasks = Arrays.asList(task);

        when(taskService.getTasksForMonth()).thenReturn(tasks);

        mockMvc.perform(get("/api/tasks/month"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        verify(taskService, times(1)).getTasksForMonth();
    }

    @Test
    void getTasksByCompletionStatus_CompletedTrue_ReturnsCompletedTasks() throws Exception {
        TaskResponse task = new TaskResponse();
        task.setId(1L);
        task.setTitle("Completed Task");
        task.setCompleted(true);

        List<TaskResponse> tasks = Arrays.asList(task);

        when(taskService.getTasksByCompletionStatus(true)).thenReturn(tasks);

        mockMvc.perform(get("/api/tasks/filter")
                .param("completed", "true"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].completed").value(true));

        verify(taskService, times(1)).getTasksByCompletionStatus(true);
    }

    @Test
    void createTask_InvalidRequest_ReturnsBadRequest() throws Exception {
        TaskRequest request = new TaskRequest();
        request.setTitle(""); 
        request.setDueDate(LocalDateTime.now());

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());

        verify(taskService, never()).createTask(any(TaskRequest.class));
    }
}