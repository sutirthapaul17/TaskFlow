package com.example.TaskFlow.Controller;


import com.example.TaskFlow.Entity.Task;
import com.example.TaskFlow.Entity.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/user/{id}")
    public List<Task> getAllTaskOfAUser(@PathVariable Long id){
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

    @GetMapping
    public List<User> getAllUsers(){
        return List.of();
    }

    @DeleteMapping("/user/{userId}")
    public String deleteUser(@PathVariable Long userId){
        return "Delete user called from admin";
    }

    @DeleteMapping("/user/delete/{userId}/{taskId}")
    public String deleteATaskOfAUser(@PathVariable Long userId,
                                   @PathVariable Long taskId){
        return "Task of a user deleted";
    }

}
