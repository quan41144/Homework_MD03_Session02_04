package com.example.__Layer_Architecture.service.impl;

import com.example.__Layer_Architecture.model.entity.Task;
import com.example.__Layer_Architecture.model.entity.User;
import com.example.__Layer_Architecture.repository.ITaskRepository;
import com.example.__Layer_Architecture.service.ITaskService;
import com.example.__Layer_Architecture.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService implements ITaskService {
    private final ITaskRepository taskRepository;
    private final IUserService userService;
    @Autowired
    public TaskService(ITaskRepository taskRepository, IUserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }

    @Override
    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task addTask(Task newTask) {
        User user = userService.findUserById(newTask.getAssignedTo());
        if (user != null) {
            taskRepository.findAll().add(newTask);
            return newTask;
        }
        return null;
    }
}
