package com.TaskFlow.service.impl;

import com.TaskFlow.entity.Task;
import com.TaskFlow.repository.TaskRepository;
import com.TaskFlow.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {
    @Autowired
    private TaskRepository taskRepository;
    public boolean deleteTask(Long taskId) {

        // Get currently logged-in user's email
        String loggedInUserEmail = SecurityContextHolder.getContext().getAuthentication().getName();

        // Find the task by ID
        Optional<Task> optionalTask = taskRepository.findById(taskId);

        if (optionalTask.isPresent()) {
            Task task = optionalTask.get();

            // Check if the task belongs to the logged-in user
            if (task.getUser().getEmail().equals(loggedInUserEmail)) {
                taskRepository.delete(task);
                return true;
            }
        }
        return false; // Task not found or not owned by user
    }


}
