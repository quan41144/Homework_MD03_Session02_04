package com.example.__Layer_Architecture.repository;

import com.example.__Layer_Architecture.model.entity.User;

import java.util.List;

public interface IUserRepository {
    List<User> findAll();
    User findById(long id);
}
