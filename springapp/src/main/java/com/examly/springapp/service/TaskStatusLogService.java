package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import java.util.List;

public interface TaskStatusLogService {
TaskStatusLog addStatusLog(TaskStatusLog log);
List<TaskStatusLog> getAllStatusLogs();
TaskStatusLog getStatusLogById(int id);
List<TaskStatusLog> getLogsByTask(int taskId);
List<TaskStatusLog> getStatusLogsByOldStatus(String oldStatus);
}
