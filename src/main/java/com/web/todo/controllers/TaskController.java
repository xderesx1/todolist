package com.web.todo.controllers;

import com.web.todo.entity.Task;
import com.web.todo.entity.User;
import com.web.todo.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public String getAllTasks(Model model, Principal principal, @RequestParam(value = "sort", required = false) String sort){
        String username = principal.getName();
        List<Task> tasks = taskService.getTaskByUser_UsernameSorted(username, sort);
        model.addAttribute("tasks", tasks);
        model.addAttribute("currentSort", sort);
        return "task-list";
    }

    @GetMapping("/new")
    public String newTask(Model model){
        model.addAttribute("task", new Task());
        return "task-form";
    }

    @PostMapping("/save")
    public String saveTask(@ModelAttribute("task") Task task, @AuthenticationPrincipal User user){
        task.setUser(user);
        taskService.saveTask(task);
        return "redirect:/tasks";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable("id") Long id){
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    @GetMapping("/toggle-status/{id}")
    public String toggleStatus(@PathVariable("id") Long id){
        Task task = taskService.getTaskById(id);
        task.setCompleted(!task.isCompleted());
        taskService.saveTask(task);
        return "redirect:/tasks";
    }

    @GetMapping("/edit/{id}")
    public String editTask(@PathVariable("id") Long id, Model model){
        Task task = taskService.getTaskById(id);
        model.addAttribute("task", taskService.getTaskById(id));
        return "task-form";
    }
}
