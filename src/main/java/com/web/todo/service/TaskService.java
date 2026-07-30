package com.web.todo.service;

import com.web.todo.entity.Task;
import com.web.todo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public List<Task> getPriorityTasks(Boolean completed){
        return taskRepository.findByPriority(completed);
    }

    public Task getTaskById(Long id){
        return taskRepository.findById(id).orElse(null);
    }

    public void saveTask(Task task){
        taskRepository.save(task);
    }

    public void deleteTask(Long id){
        taskRepository.deleteById(id);
    }

    public List<Task> getTaskByUser_Username(String username){
        return taskRepository.findTaskByUser_Username(username);
    }

    public List<Task> getTaskByUser_UsernameSorted(String username, String sortByCompleted) {
        Sort sort;
        if ("asc".equalsIgnoreCase(sortByCompleted)) {
            // Сначала невыполненные (false), потом выполненные (true)
            sort = Sort.by("completed").ascending();
        } else {
            // По умолчанию: сначала выполненные (true), потом невыполненные (false)
            sort = Sort.by("completed").descending();
        }
        return taskRepository.findTaskByUser_Username(username, sort);
    }
}
