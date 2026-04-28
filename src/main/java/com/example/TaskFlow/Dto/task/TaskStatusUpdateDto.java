package com.example.TaskFlow.Dto.task;

import com.example.TaskFlow.Entity.Types.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class TaskStatusUpdateDto {

    @NotBlank(message = "Status is required")
    private TaskStatus status; // PENDING, IN_PROGRESS, COMPLETED
}
