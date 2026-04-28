package com.example.TaskFlow.Controller;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {


    @GetMapping("/me/{userId}")
    public String getUserById(@PathVariable long userId){
        return "Get user by id called";
    }

    @GetMapping("/me")
    public String getUserByEmail(@RequestBody String email){
        return "Get user by email called";
    }


}
