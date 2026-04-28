package com.example.TaskFlow.Dto.task;


import com.example.TaskFlow.Entity.Types.TaskPriority;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskUpdateRequestDto {

    @Size(max = 100, message = "Title must not exceed 100 characters")
    private String title;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    private LocalDate dueDate;

    private TaskPriority priority;
}
