package com.example.final_exam_task_manager.model.dto;

import com.example.final_exam_task_manager.validator.UniqueTaskName;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;


import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TaskDTO {
    private int task_id;

    @NotBlank(message = "Ten cong viec khong duoc de trong")
    private String task_name;

    @NotBlank(message = "Ten nguoi thuc hien khong duoc de trong")
    @UniqueTaskName
    private  String assignee_name;

    @NotNull(message = "Ngay het han khong duoc trong")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate due_date;

    private String priority;

    private String description;
    @NotNull
    private Byte status;

}
