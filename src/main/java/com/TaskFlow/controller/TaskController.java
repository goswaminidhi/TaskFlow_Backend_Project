package com.TaskFlow.controller;


import com.TaskFlow.dto.CurrentUserUtil;
import com.TaskFlow.entity.Task;
import com.TaskFlow.entity.User;
import com.TaskFlow.repository.TaskRepository;
import com.TaskFlow.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private CurrentUserUtil currentUserUtil;


    @PostMapping("/create")
    public ResponseEntity<?> createTask(@RequestBody Task task) {
        User currentUser = currentUserUtil.getCurrentUser();
        task.setUser(currentUser);
        Task savedTask = taskRepository.save(task);
        return ResponseEntity.ok(savedTask);
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllTasksForCurrentUser() {
        User currentUser = currentUserUtil.getCurrentUser();
        List<Task> tasks = taskRepository.findByUser(currentUser);
        return ResponseEntity.ok(tasks);
    }
    @DeleteMapping("/{taskId}")
    public ResponseEntity<String> deleteTask(@PathVariable Long taskId) {
        boolean deleted = taskService.deleteTask(taskId);

        if (deleted) {
            return ResponseEntity.ok("Task deleted successfully.");
        } else {
            return ResponseEntity.status(404).body("Task not found or you are not authorized to delete it.");
        }
    }
}
