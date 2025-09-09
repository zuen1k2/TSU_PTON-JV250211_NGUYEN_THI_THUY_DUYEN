package com.example.final_exam_task_manager.service;

import com.example.final_exam_task_manager.model.entity.Task;

import java.util.List;

public interface TaskService {
    List<Task> findAll();
    Task findById(int task_id);
    Task findByTaskName(String task_name);
    boolean save(Task task);
    boolean update(Task task);
    boolean deleteById(int task_id);
}
