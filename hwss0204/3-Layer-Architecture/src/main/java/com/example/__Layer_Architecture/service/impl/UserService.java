package com.example.__Layer_Architecture.service.impl;

import com.example.__Layer_Architecture.model.entity.User;
import com.example.__Layer_Architecture.repository.IUserRepository;
import com.example.__Layer_Architecture.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService {
    private final IUserRepository userRepository;
    @Autowired
    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User findUserById(long id) {
        return userRepository.findById(id);
    }
}
