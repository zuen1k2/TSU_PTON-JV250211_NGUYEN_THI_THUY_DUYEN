package com.example.final_exam_task_manager.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "task_id")
    private int task_id;
    @Column(name = "task_name", nullable = false,unique = true,columnDefinition = "varchar(100)")
    private String task_name;
    @Column(name = "assignee_name",nullable = false,columnDefinition = "varchar(100)")
    private  String assignee_name;
    @Column(name = "due_date",nullable = false)
    private LocalDate due_date;
    @Column(name = "priority",columnDefinition = "varchar(20)")
    private String priority;
    @Column(name = "description",columnDefinition = "text")
    private String description;
    @Column(name = "status")
    private Byte status= 1;



}
