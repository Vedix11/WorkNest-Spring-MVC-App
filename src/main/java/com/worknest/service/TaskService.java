package com.worknest.service;

import com.worknest.model.Task;
import com.worknest.model.User;

import java.util.Date;
import java.util.List;

public interface TaskService {
    void createTask(String title, String description, Date startDate, Date dueDate, User assignedTo);
    void updateTaskStatus(int taskId, Task.Status status);
    void addTaskComment(int taskId, String comment);
    List<Task> getAllTasks();
    List<Task> getTasksForUser(int userId);
    Task getTaskById(int taskId);
}