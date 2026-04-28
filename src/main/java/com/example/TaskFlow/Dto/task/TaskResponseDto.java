package com.example.TaskFlow.Dto.task;

import com.example.TaskFlow.Entity.Types.TaskPriority;
import com.example.TaskFlow.Entity.Types.TaskStatus;
import lombok.Data;

import java.time.LocalDate;


@Data
public class TaskResponseDto {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDate dueDate;

    private Long userId;
    private String username;
}
