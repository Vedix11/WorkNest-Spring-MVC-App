package com.worknest.service;

import com.worknest.dao.TaskDao;
import com.worknest.dao.UserDao;
import com.worknest.model.Task;
import com.worknest.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskDao taskDao;

    @Autowired
    private UserDao userDao;

    @Override
    @Transactional
    public void createTask(String title, String description, Date startDate, Date dueDate, User assignedTo) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setStartDate(startDate);
        task.setDueDate(dueDate);
        task.setAssignedTo(assignedTo);
        task.setStatus(Task.Status.PENDING); // Default status
        taskDao.save(task);
    }

    @Override
    @Transactional
    public void updateTaskStatus(int taskId, Task.Status status) {
        Task task = taskDao.findById(taskId);
        if (task != null) {
            task.setStatus(status);
            taskDao.save(task);
        }
    }
    
    @Override
    @Transactional
    public void addTaskComment(int taskId, String comment) {
        Task task = taskDao.findById(taskId);
        if (task != null) {
            task.setComments(comment);
            taskDao.save(task);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> getAllTasks() {
        return taskDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Task> getTasksForUser(int userId) {
        return taskDao.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public Task getTaskById(int taskId) {
        return taskDao.findById(taskId);
    }
}