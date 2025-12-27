package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "task_assignments")
public class TaskAssignment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @ManyToOne
    @JoinColumn(name = "task_id")
    private Task task;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    private String assignedDate;
    
    public TaskAssignment() {}
    
    public TaskAssignment(int id, Task task, User user, String assignedDate) {
        this.id = id;
        this.task = task;
        this.user = user;
        this.assignedDate = assignedDate;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public Task getTask() { return task; }
    public void setTask(Task task) { this.task = task; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public String getAssignedDate() { return assignedDate; }
    public void setAssignedDate(String assignedDate) { this.assignedDate = assignedDate; }
}
