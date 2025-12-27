package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.repository.TaskStatusLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {

@Autowired
private TaskStatusLogRepository repository;

public TaskStatusLog addStatusLog(TaskStatusLog log){
return repository.save(log);
}

public List<TaskStatusLog> getAllStatusLogs(){
return repository.findAll();
}

public TaskStatusLog getStatusLogById(int id){
return repository.findById(id).orElse(null);
}

public List<TaskStatusLog> getLogsByTask(int taskId){
return repository.findByTaskId(taskId);
}

public List<TaskStatusLog> getStatusLogsByOldStatus(String oldStatus){
return repository.findByOldStatus(oldStatus);
}
}
