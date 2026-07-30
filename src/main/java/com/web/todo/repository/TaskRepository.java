package com.web.todo.repository;

import com.web.todo.entity.Task;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByPriority(Boolean completed);
    List<Task> findTaskByUser_Username(String username);
    List<Task> findTaskByUser_Username(String username, Sort sort);
}
