package com.example.TaskFlow.Service;

import com.example.TaskFlow.Dto.task.TaskCreateRequestDto;
import com.example.TaskFlow.Dto.task.TaskResponseDto;
import com.example.TaskFlow.Dto.task.TaskStatusUpdateDto;
import com.example.TaskFlow.Dto.task.TaskUpdateRequestDto;
import com.example.TaskFlow.Entity.Task;
import com.example.TaskFlow.Entity.User;

import java.util.List;

public interface TaskService {
    //=====create============

    // USER + ADMIN
    TaskResponseDto createTask(TaskCreateRequestDto task);


    //==================Read==========
    // USER → own tasks
    // ADMIN → all tasks
    List<TaskResponseDto> getTasks();

    // USER → own task only
    // ADMIN → any task
    TaskResponseDto getTaskById(Long taskId);

    TaskResponseDto getTaskByUser(User user);


    //==============update======================
    // USER → own task only
    void updateTaskStatus(Long taskId, TaskStatusUpdateDto dto);


    // USER → own task only
    // ADMIN → any task
    TaskResponseDto updateTask(Long taskId, TaskUpdateRequestDto dto);

    //=====================Delete======================
    // USER → own task only
    // ADMIN → any task
    void deleteTask(Long taskId);
}
