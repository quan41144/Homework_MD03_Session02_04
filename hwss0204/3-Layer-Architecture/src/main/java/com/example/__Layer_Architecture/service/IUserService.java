package com.example.__Layer_Architecture.service;

import com.example.__Layer_Architecture.model.entity.User;

import java.util.List;

public interface IUserService {
    List<User> findAllUsers();
    User findUserById(long id);
}
