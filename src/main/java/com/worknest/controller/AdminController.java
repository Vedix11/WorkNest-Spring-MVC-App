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

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpSession;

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
            return "redirect:/login"; // If not admin, kick to login page
        }
        // Get all users to populate the 'Assign To' dropdown in the form
        List<User> allUsers = userService.getAllUsers();
        // We only want to assign tasks to users with the 'USER' role
        List<User> standardUsers = allUsers.stream()
                .filter(user -> user.getRole() == User.Role.USER)
                .collect(Collectors.toList());
        model.addAttribute("users", standardUsers);
        
        // Get all tasks and categorize them for display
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
                // If the due date is in the past and it's not complete, it's delayed.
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
                             @RequestParam("userId") int userId) {

        User assignedUser = userService.getUserById(userId);
        
        // Convert date strings from form to Date objects
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date startDate = formatter.parse(startDateStr);
            Date dueDate = formatter.parse(dueDateStr);
            
            taskService.createTask(title, description, startDate, dueDate, assignedUser);
            
        } catch (ParseException e) {
            // In a real app, handle this error more gracefully
            e.printStackTrace();
            return "redirect:/admin/dashboard?error=dateformat";
        }

        return "redirect:/admin/dashboard";
    }
}