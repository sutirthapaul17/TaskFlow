package com.example.TaskFlow.Service.Impl;

import com.example.TaskFlow.Dto.task.TaskCreateRequestDto;
import com.example.TaskFlow.Dto.task.TaskResponseDto;
import com.example.TaskFlow.Dto.task.TaskStatusUpdateDto;
import com.example.TaskFlow.Dto.task.TaskUpdateRequestDto;
import com.example.TaskFlow.Entity.Task;
import com.example.TaskFlow.Entity.Types.Role;
import com.example.TaskFlow.Entity.Types.TaskStatus;
import com.example.TaskFlow.Entity.User;
import com.example.TaskFlow.Repository.TaskRepo;
import com.example.TaskFlow.Repository.UserRepo;
import com.example.TaskFlow.Service.TaskService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private static final Logger log =
            LoggerFactory.getLogger(TaskServiceImpl.class);
    private final TaskRepo taskRepository;
    private final UserRepo userRepository;

    // ========================= CREATE =========================

    @Override
    public TaskResponseDto createTask(TaskCreateRequestDto dto) {
        User currentUser = getCurrentUser();

        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setDueDate(dto.getDueDate());
        task.setPriority(dto.getPriority());
        task.setStatus(TaskStatus.PENDING); // default
        task.setUser(currentUser);

        Task savedTask = taskRepository.save(task);
        return null;
    }

    // ========================= READ =========================

    /**
     * USER  -> only own tasks
     * ADMIN -> all tasks
     */
    @Override
    public List<TaskResponseDto> getTasks() {

        User currentUser = getCurrentUser();

        List<Task> tasks;

        if (isAdmin(currentUser)) {
            tasks = taskRepository.findAll();
        } else {
            tasks = taskRepository.findByUserId(currentUser.getId());
        }

        return null;
    }

    @Override
    public TaskResponseDto getTaskById(Long taskId) {
        User currentUser = getCurrentUser();
        Task task = getTaskOrThrow(taskId);

        enforceOwnershipOrAdmin(task, currentUser, "view");

        return null;
    }

    @Override
    public TaskResponseDto getTaskByUser(User user) {
        return null;
    }

    // ========================= UPDATE =========================

    @Override
    public TaskResponseDto updateTask(Long taskId, TaskUpdateRequestDto dto) {
        User currentUser = getCurrentUser();
        Task task = getTaskOrThrow(taskId);

        enforceOwnershipOrAdmin(task, currentUser, "update");

        logAdminActionIfNeeded(currentUser, task, "UPDATED");

        if (dto.getTitle() != null)
            task.setTitle(dto.getTitle());

        if (dto.getDescription() != null)
            task.setDescription(dto.getDescription());

        if (dto.getDueDate() != null)
            task.setDueDate(dto.getDueDate());

        if (dto.getPriority() != null)
            task.setPriority(dto.getPriority());

        Task updated = taskRepository.save(task);
        return null;
    }

    @Override
    public void updateTaskStatus(Long taskId, TaskStatusUpdateDto dto){
        User currentUser = getCurrentUser();
        Task task = getTaskOrThrow(taskId);

        enforceOwnershipOrAdmin(task, currentUser, "update status");

        logAdminActionIfNeeded(currentUser, task, "UPDATED STATUS");

        task.setStatus(dto.getStatus());
        taskRepository.save(task);

    }

    // ========================= DELETE =========================

    @Override
    public void deleteTask(Long taskId) {

        User currentUser = getCurrentUser();
        Task task = getTaskOrThrow(taskId);

        enforceOwnershipOrAdmin(task, currentUser, "delete");

        logAdminActionIfNeeded(currentUser, task, "DELETED");

        taskRepository.delete(task);
    }



    //==========================Helper functions==================
//    private TaskResponseDto mapToDto(Task task) {
//
//        TaskResponseDto dto = new TaskResponseDto();
//        dto.setId(task.getId());
//        dto.setTitle(task.getTitle());
//        dto.setDescription(task.getDescription());
//        dto.setDueDate(task.getDueDate());
//        dto.setPriority(task.getPriority());
//        dto.setStatus(task.getStatus());
//        dto.setUserId(task.getUser().getId());
//        dto.setUsername(task.getUser().getUserName());
//
//        return dto;
//    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            throw new AccessDeniedException("Unauthenticated request");
        }
        return userRepository.findByUserName(auth.getName())
                .orElseThrow(()-> new EntityNotFoundException("User Not found"));
    }

    private boolean isAdmin(User user) {
        return user.getRole() == Role.ADMIN;
    }

    private Task getTaskOrThrow(Long taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Task not found"));
    }

    private void enforceOwnershipOrAdmin(Task task,
                                         User user,
                                         String action) {

        if (!isAdmin(user) &&
                !task.getUser().getId().equals(user.getId())) {
            throw new AccessDeniedException(
                    "You are not allowed to " + action + " this task"
            );
        }
    }

    private void logAdminActionIfNeeded(User admin,
                                        Task task,
                                        String action) {

//        if (isAdmin(admin) &&
//                !task.getUser().getId().equals(admin.getId())) {
//
//            log.warn(
//                    "ADMIN [{}] {} TASK [{}] of USER [{}]",
//                    admin.getUserName(),
//                    action,
//                    task.getId(),
//                    task.getUser().getUserName()
//            );
//        }
    }


}
