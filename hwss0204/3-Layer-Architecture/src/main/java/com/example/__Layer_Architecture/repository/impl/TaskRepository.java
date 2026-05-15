package com.example.__Layer_Architecture.repository.impl;

import com.example.__Layer_Architecture.model.entity.Task;
import com.example.__Layer_Architecture.repository.ITaskRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository implements ITaskRepository {
    private List<Task> tasks = new ArrayList<>();
    public TaskRepository() {
        tasks.add(new Task(1L, "Thiết kế Database", "Tạo các bảng User và Task", "high", 1L));
        tasks.add(new Task(2L, "Cài đặt Spring Boot", "Khởi tạo dự án với Spring Initializr", "medium", 1L));
        tasks.add(new Task(3L, "Viết Unit Test", "Kiểm tra logic tầng Service", "low", 2L));
        tasks.add(new Task(4L, "Xây dựng Controller", "Viết các Endpoint cho User", "high", 2L));
        tasks.add(new Task(5L, "Cấu hình Security", "Thiết lập phân quyền Admin/User", "medium", 3L));
        tasks.add(new Task(6L, "Tối ưu Query", "Sử dụng Index cho bảng Task", "low", 3L));
        tasks.add(new Task(7L, "Viết tài liệu API", "Tạo file design.md mô tả Endpoint", "high", 1L));
        tasks.add(new Task(8L, "Fix bug Validation", "Kiểm tra lỗi @RequestBody trống", "medium", 2L));
        tasks.add(new Task(9L, "Deploy thử nghiệm", "Đẩy code lên môi trường staging", "low", 1L));
        tasks.add(new Task(10L, "Review Code", "Kiểm tra logic Dependency Injection", "high", 3L));
    }
    @Override
    public List<Task> findAll() {
        return tasks;
    }
}
