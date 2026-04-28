package com.example.TaskFlow.Controller;


import com.example.TaskFlow.Dto.task.TaskResponseDto;
import com.example.TaskFlow.Entity.Task;
import com.example.TaskFlow.Entity.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {


    @PostMapping("/create")
    public String createTask(){
        return "create task called";
    }

    @GetMapping("/get/{id}")
    public String getTaskById(@PathVariable Long id){
        return "Get task by id";
    }

    @GetMapping("/get/user")
    public List<Task> getTaskByUser(User user){
        List<Task> tasks = new ArrayList<>();

        Task task1 = new Task();
        task1.setId(1L);
        task1.setTitle("task1");
        task1.setDescription("task1 description");

        Task task2 = new Task();
        task2.setId(2L);
        task2.setTitle("task2");
        task2.setDescription("task2 description");

        tasks.add(task1);
        tasks.add(task2);


        return tasks;
    }

    @PutMapping("/update")
    public String updateTask(@RequestBody Task task){
        return "Update task called";
    }

    @DeleteMapping("/delete/{taskId}")
    public String deleteTask(@PathVariable Long taskId){
        return "Delete task";
    }


}
