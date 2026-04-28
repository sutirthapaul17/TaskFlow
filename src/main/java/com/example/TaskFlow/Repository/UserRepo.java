package com.example.TaskFlow.Repository;

import com.example.TaskFlow.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUserName(String username);

    Optional<User> findById(Long id);

    boolean existsByEmail(String email);
    boolean existsByUserName(String username);

    Optional<User> findByUserNameOrEmail(String userName, String email);
}
