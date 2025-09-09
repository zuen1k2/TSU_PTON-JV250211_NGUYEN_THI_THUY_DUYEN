package com.example.final_exam_task_manager.controller;

import com.example.final_exam_task_manager.model.dto.TaskDTO;
import com.example.final_exam_task_manager.model.entity.Task;
import com.example.final_exam_task_manager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    @Autowired
    private TaskService taskService;
    @GetMapping
    public String taskList(Model model) {
        model.addAttribute("tasks", taskService.findAll());
        return "taskList";
    }
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("task", new TaskDTO());
        return "addTask";
    }
    @PostMapping("/add")
    public String addTask(@Valid @ModelAttribute("task") TaskDTO taskDTO, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "addTask";
        }
        Task task = new Task();
        task.setTask_name(taskDTO.getTask_name());
        task.setAssignee_name(taskDTO.getAssignee_name());
        task.setDue_date(taskDTO.getDue_date());
        task.setPriority(taskDTO.getPriority());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(taskDTO.getStatus());
        taskService.save(task);
        model.addAttribute("message", "Them cong viec thanh cong!");
        return "redirect:/tasks";
    }
    @GetMapping("/edit/{task_id}")
    public String showEditForm(@PathVariable int task_id, Model model) {
        Task task = taskService.findById(task_id);
        if (task == null) {
            return "redirect:/tasks";
        }
        TaskDTO taskDTO = new TaskDTO();
        taskDTO.setTask_name(task.getTask_name());
        taskDTO.setAssignee_name(task.getAssignee_name());
        taskDTO.setDue_date(task.getDue_date());
        taskDTO.setPriority(task.getPriority());
        taskDTO.setDescription(task.getDescription());
        taskDTO.setStatus(task.getStatus());
        model.addAttribute("task", taskDTO);
        return "editTask";
    }
    @PostMapping("/edit/{task_id}")
    public String updateTask (@PathVariable("task_id") int task_id,@Valid @ModelAttribute("task") TaskDTO taskDTO,
                              BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "editTask";
        }
        Task task = taskService.findById(task_id);
        if (task == null) {
            return "redirect:/tasks";
        }
        task.setTask_name(taskDTO.getTask_name());
        task.setAssignee_name(taskDTO.getAssignee_name());
        task.setDue_date(taskDTO.getDue_date());
        task.setPriority(taskDTO.getPriority());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(taskDTO.getStatus());
        taskService.update(task);
        model.addAttribute("message", "Cap nhat thanh cong!");
        return "redirect:/tasks";
    }
    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable("id") int task_id, RedirectAttributes redirectAttributes) {
        Task task = taskService.findById(task_id);
        if (task != null) {
            taskService.deleteById(task_id);
            redirectAttributes.addFlashAttribute("message","Xoa cong viec thanh cong!");
        } else {
            redirectAttributes.addFlashAttribute("message","Khong tim thay cong viec");
        }
        return "redirect:/tasks";

    }
}
