package com.example.__Layer_Architecture.repository;

import com.example.__Layer_Architecture.model.entity.Task;

import java.util.List;

public interface ITaskRepository {
    List<Task> findAll();
}
