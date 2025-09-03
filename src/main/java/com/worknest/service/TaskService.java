package com.worknest.service;

import com.worknest.model.Task;
import com.worknest.model.User;
import java.util.Date;
import java.util.List;
import java.util.Set;

public interface TaskService {

    void updateTaskStatus(int taskId, Task.Status status);
    void addTaskComment(int taskId, String comment);
    List<Task> getAllTasks();
    List<Task> getTasksForUser(int userId);
    Task getTaskById(int taskId);
    
    // This is now the only method for creating tasks
    void createTaskForMultipleUsers(String title, String description, Date startDate, Date dueDate, Set<User> assignedUsers);
}