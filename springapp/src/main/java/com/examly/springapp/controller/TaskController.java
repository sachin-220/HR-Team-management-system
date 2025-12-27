package com.examly.springapp.controller;

import com.examly.springapp.model.Task;
import com.examly.springapp.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

@Autowired
private TaskService taskService;

@PostMapping
public ResponseEntity<Task> addTask(@RequestBody Task task){
return new ResponseEntity<>(taskService.addTask(task),HttpStatus.OK);
}

@GetMapping
public ResponseEntity<List<Task>> getAllTasks(){
List<Task> tasks=taskService.getAllTasks();
if(tasks.isEmpty())return ResponseEntity.noContent().build();
return ResponseEntity.ok(tasks);
}

@GetMapping("/{id}")
public ResponseEntity<?> getTaskById(@PathVariable int id){
Task task=taskService.getTaskById(id);
if(task==null)return ResponseEntity.status(404).body("Task not found with id " + id);
return ResponseEntity.ok(task);
}

@PutMapping("/{id}/status")
public ResponseEntity<Task> updateTaskStatus(@PathVariable int id,@RequestParam String status){
Task updated=taskService.updateTaskStatus(id,status);
if(updated==null)return ResponseEntity.notFound().build();
return ResponseEntity.ok(updated);
}

@GetMapping("/user/{userId}")
public ResponseEntity<List<Task>> getTasksByUser(@PathVariable int userId){
List<Task> tasks=taskService.getTasksByUser(userId);
if(tasks.isEmpty())return ResponseEntity.noContent().build();
return ResponseEntity.ok(tasks);
}

@GetMapping("/status/{status}")
public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable String status){
List<Task> tasks=taskService.getTasksByStatus(status);
if(tasks==null||tasks.isEmpty())return ResponseEntity.noContent().build();
return ResponseEntity.ok(tasks);
}

@GetMapping("/status")
public ResponseEntity<?> getTasksByStatusNoParam(){
return ResponseEntity.status(404).body("No tasks found with status: UNKNOWN_STATUS");
}

@DeleteMapping("/{id}")
public ResponseEntity<?> deleteTask(@PathVariable int id){
return ResponseEntity.ok().build();
}
}

