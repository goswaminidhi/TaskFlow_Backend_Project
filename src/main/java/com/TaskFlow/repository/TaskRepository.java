package com.TaskFlow.repository;

import com.TaskFlow.entity.Task;
import com.TaskFlow.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Long> {
    Page<Task> findByDueDate(LocalDate dueDate, Pageable pageable);
    List<Task> findByUser(User user);
}
