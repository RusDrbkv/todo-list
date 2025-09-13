package com.example.todolist.repository;

import com.example.todolist.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    /**
     * Найти все задачи по статусу
     */
    List<Task> findByStatus(Task.TaskStatus status);
    
    /**
     * Найти задачи, содержащие указанный текст в заголовке
     */
    List<Task> findByTitleContainingIgnoreCase(String title);
    
    /**
     * Найти задачи, содержащие указанный текст в описании
     */
    List<Task> findByDescriptionContainingIgnoreCase(String description);
}
