package com.example.TaskFlow.Repository;

import com.example.TaskFlow.Entity.Task;
import com.example.TaskFlow.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepo extends JpaRepository<Task,Long> {
    List<Task> findByUser(User user);
    List<Task> findByUserId(Long id);
}
