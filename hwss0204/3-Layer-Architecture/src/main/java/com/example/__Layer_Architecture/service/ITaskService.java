package com.example.__Layer_Architecture.service;

import com.example.__Layer_Architecture.model.entity.Task;

import java.util.List;

public interface ITaskService {
    List<Task> findAllTasks();
    Task addTask(Task newTask);
}
