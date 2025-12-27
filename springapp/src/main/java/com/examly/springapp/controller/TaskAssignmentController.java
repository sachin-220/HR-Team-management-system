package com.examly.springapp.controller;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.service.TaskAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {
    
    @Autowired
    private TaskAssignmentService service;
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAssignmentsByUserId(@PathVariable int userId) {
        List<TaskAssignment> assignments = service.getAssignmentsByUserId(userId);
        if (assignments == null || assignments.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No assignments found for user id: " + userId);
        }
        return ResponseEntity.ok(assignments);
    }
}
