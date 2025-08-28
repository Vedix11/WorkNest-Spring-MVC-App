package com.worknest.controller;

import com.worknest.model.Task;
import com.worknest.model.User;
import com.worknest.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/tasks")
    public String showUserTasks(HttpSession session, Model model) {
        // Security Check: Ensure a user is logged in
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login";
        }

        List<Task> myTasks = taskService.getTasksForUser(loggedInUser.getId());
        model.addAttribute("tasks", myTasks);
        model.addAttribute("user", loggedInUser);

        return "user-dashboard";
    }

    @PostMapping("/tasks/update")
    public String updateTaskStatus(@RequestParam int taskId,
                                   @RequestParam Task.Status status,
                                   HttpSession session) {
        // Security Check: Ensure a user is logged in
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }
        
        taskService.updateTaskStatus(taskId, status);
        return "redirect:/user/tasks";
    }

    @PostMapping("/tasks/comment")
    public String addTaskComment(@RequestParam int taskId,
                                 @RequestParam String comments,
                                 HttpSession session) {
        // Security Check: Ensure a user is logged in
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }
        
        taskService.addTaskComment(taskId, comments);
        return "redirect:/user/tasks";
    }
}