package com.examly.springapp.controller;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

@Autowired
private TaskStatusLogService service;

@PostMapping
public ResponseEntity<TaskStatusLog> addStatusLog(@RequestBody TaskStatusLog log){
return new ResponseEntity<>(service.addStatusLog(log),HttpStatus.CREATED);
}

@GetMapping
public ResponseEntity<List<TaskStatusLog>> getAllStatusLogs(){
List<TaskStatusLog> logs=service.getAllStatusLogs();
if(logs.isEmpty())return ResponseEntity.noContent().build();
return ResponseEntity.ok(logs);
}

@GetMapping("/{id}")
public ResponseEntity<TaskStatusLog> getStatusLogById(@PathVariable int id){
TaskStatusLog log=service.getStatusLogById(id);
if(log==null)return ResponseEntity.notFound().build();
return ResponseEntity.ok(log);
}

@GetMapping("/task/{taskId}")
public ResponseEntity<List<TaskStatusLog>> getLogsByTask(@PathVariable int taskId){
List<TaskStatusLog> logs=service.getLogsByTask(taskId);
if(logs.isEmpty())return ResponseEntity.noContent().build();
return ResponseEntity.ok(logs);
}

@GetMapping("/old/{oldStatus}")
public ResponseEntity<?> getStatusLogsByOldStatus(@PathVariable String oldStatus){
List<TaskStatusLog> logs=service.getStatusLogsByOldStatus(oldStatus);
if(logs==null||logs.isEmpty()){
return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No logs found with oldStatus: " + oldStatus);
}
return ResponseEntity.ok(logs);
}
}
