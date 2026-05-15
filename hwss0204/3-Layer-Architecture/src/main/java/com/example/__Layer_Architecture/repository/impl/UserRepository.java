package com.example.__Layer_Architecture.repository.impl;

import com.example.__Layer_Architecture.model.entity.User;
import com.example.__Layer_Architecture.repository.IUserRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository implements IUserRepository {
    private List<User> users = new ArrayList<>();
    public UserRepository() {
        users.add(new User(1L, "Nguyễn Đức Hồng Quân", "quan41144@gmail.com", "dev"));
        users.add(new User(2L, "Nguyễn Khánh Vân", "kvan2208@gmail.com", "tester"));
        users.add(new User(3L, "Ngô Đức Minh", "dminh0101@gmail.com", "ba"));
    }
    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public User findById(long id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
