package com.example.final_exam_task_manager.service.imp;

import com.example.final_exam_task_manager.model.entity.Task;
import com.example.final_exam_task_manager.repository.TaskRepository;
import com.example.final_exam_task_manager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImp implements TaskService {
    @Autowired
    private TaskRepository taskRepository;
    @Override
    public List<Task> findAll() {
        return taskRepository.findAll();
    }
    @Override
    public Task findById(int task_id) {
        return taskRepository.findById(task_id);
    }
    @Override
    public Task findByTaskName(String task_name) {
        return taskRepository.findByTaskName(task_name);
    }
    @Override
    public boolean save(Task task) {
        return taskRepository.save(task);
    }
    @Override
    public boolean update(Task task) {
        return taskRepository.update(task);
    }
    @Override
    public boolean deleteById(int task_id) {
        return taskRepository.deleteById(task_id);
    }

}
