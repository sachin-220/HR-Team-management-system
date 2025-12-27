package com.examly.springapp.service;

import com.examly.springapp.model.Task;
import java.util.List;

public interface TaskService {
Task addTask(Task task);
List<Task> getAllTasks();
Task getTaskById(int id);
Task updateTaskStatus(int id,String status);
List<Task> getTasksByUser(int userId);
List<Task> getTasksByStatus(String status);
}

