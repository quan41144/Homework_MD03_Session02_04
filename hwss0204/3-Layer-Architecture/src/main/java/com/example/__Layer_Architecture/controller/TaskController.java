package com.example.__Layer_Architecture.controller;

import com.example.__Layer_Architecture.model.entity.Task;
import com.example.__Layer_Architecture.service.ITaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/tasks")
public class TaskController {
    private final ITaskService taskService;
    @Autowired
    public TaskController(ITaskService taskService) {
        this.taskService = taskService;
    }
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(@RequestParam(required = false) String search) {
        List<Task> tasks = taskService.findAllTasks();
        if (search != null && !search.isEmpty()) {
            tasks = tasks.stream()
                    .filter(task -> task.getTitle().toLowerCase().contains(search.toLowerCase()))
                    .collect(Collectors.toList());
        }
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task newTask) {
        Task createdTask = taskService.addTask(newTask);
        if (createdTask != null) {
            return new ResponseEntity<>(createdTask, HttpStatus.CREATED);
        }
        else {
            return new ResponseEntity<>("User với ID " + newTask.getAssignedTo() + " không tồn tại!",   HttpStatus.BAD_REQUEST);
        }
    }
}
