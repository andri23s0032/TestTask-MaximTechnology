package com.example.taskmanager.controller;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.dto.TaskResponse;
import com.example.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
    
    private final TaskService taskService;
    
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest taskRequest) {
        TaskResponse response = taskService.createTask(taskRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTask(@PathVariable Long id) {
        TaskResponse task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest taskRequest) {
        TaskResponse updatedTask = taskService.updateTask(id, taskRequest);
        return ResponseEntity.ok(updatedTask);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<TaskResponse> toggleTaskCompletion(@PathVariable Long id) {
        TaskResponse updatedTask = taskService.toggleTaskCompletion(id);
        return ResponseEntity.ok(updatedTask);
    }
    
    @GetMapping("/today")
    public ResponseEntity<List<TaskResponse>> getTasksForToday() {
        List<TaskResponse> tasks = taskService.getTasksForToday();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/week")
    public ResponseEntity<List<TaskResponse>> getTasksForWeek() {
        List<TaskResponse> tasks = taskService.getTasksForWeek();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/month")
    public ResponseEntity<List<TaskResponse>> getTasksForMonth() {
        List<TaskResponse> tasks = taskService.getTasksForMonth();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/filter")
    public ResponseEntity<List<TaskResponse>> getTasksByCompletionStatus(
            @RequestParam boolean completed) {
        List<TaskResponse> tasks = taskService.getTasksByCompletionStatus(completed);
        return ResponseEntity.ok(tasks);
    }
}