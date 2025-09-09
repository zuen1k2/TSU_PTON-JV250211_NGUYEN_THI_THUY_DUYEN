package com.example.final_exam_task_manager.validator;

import com.example.final_exam_task_manager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

@Component
public class CheckUniqueTaskName implements ConstraintValidator<UniqueTaskName, String> {
    @Autowired
    private TaskService taskService;
    @Override
    public boolean isValid (String task_name, ConstraintValidatorContext constraintValidatorContext){
        if (task_name == null || task_name.isEmpty()){
            return true;
        }
        return taskService.findByTaskName(task_name) == null;
    }


}
