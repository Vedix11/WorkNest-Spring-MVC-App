package com.worknest.controller;

import com.worknest.model.Task;
import com.worknest.model.User;
import com.worknest.service.TaskService;
import com.worknest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import javax.servlet.http.HttpSession;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;
    @Autowired
    private TaskService taskService;

    @GetMapping("/dashboard")
    public String showDashboard(Model model, HttpSession session) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser == null || loggedInUser.getRole() != User.Role.ADMIN) {
            return "redirect:/login";
        }
        
        // Fetches users for the dropdown form
        List<User> allUsers = userService.getAllUsers();
        List<User> standardUsers = allUsers.stream()
                .filter(user -> user.getRole() == User.Role.USER)
                .collect(Collectors.toList());
        model.addAttribute("users", standardUsers);
        
        // Fetches and categorizes all tasks
        List<Task> allTasks = taskService.getAllTasks();
        Date today = new Date();

        List<Task> pendingTasks = new ArrayList<>();
        List<Task> inProgressTasks = new ArrayList<>();
        List<Task> completedTasks = new ArrayList<>();
        List<Task> delayedTasks = new ArrayList<>();

        for (Task task : allTasks) {
            if (task.getStatus() == Task.Status.COMPLETED) {
                completedTasks.add(task);
            } else if (task.getDueDate().before(today)) {
                delayedTasks.add(task);
            } else if (task.getStatus() == Task.Status.PENDING) {
                pendingTasks.add(task);
            } else if (task.getStatus() == Task.Status.IN_PROGRESS) {
                inProgressTasks.add(task);
            }
        }
        
        model.addAttribute("pendingTasks", pendingTasks);
        model.addAttribute("inProgressTasks", inProgressTasks);
        model.addAttribute("completedTasks", completedTasks);
        model.addAttribute("delayedTasks", delayedTasks);

        return "admin-dashboard";
    }

    @PostMapping("/tasks/create")
    public String createTask(@RequestParam String title,
                             @RequestParam String description,
                             @RequestParam("startDate") String startDateStr,
                             @RequestParam("dueDate") String dueDateStr,
                             @RequestParam("userIds") List<Integer> userIds) {

        Set<User> assignedUsers = userIds.stream()
                                         .map(id -> userService.getUserById(id))
                                         .collect(Collectors.toSet());
        
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date startDate = formatter.parse(startDateStr);
            Date dueDate = formatter.parse(dueDateStr);
            
            taskService.createTaskForMultipleUsers(title, description, startDate, dueDate, assignedUsers);
            
        } catch (ParseException e) {
            e.printStackTrace();
            return "redirect:/admin/dashboard?error=dateformat";
        }

        return "redirect:/admin/dashboard";
    }
}