package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Task {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private int id;
private String title;
private String description;
private String status;
private String priority;
private String dueDate;

@Column(name="user_id")
private int userId;

@ManyToOne
@JoinColumn(name="user_id", insertable=false, updatable=false)
private User createdBy;

public Task(){}

public int getId(){return id;}
public void setId(int id){this.id=id;}
public String getTitle(){return title;}
public void setTitle(String title){this.title=title;}
public String getDescription(){return description;}
public void setDescription(String description){this.description=description;}
public String getStatus(){return status;}
public void setStatus(String status){this.status=status;}
public String getPriority(){return priority;}
public void setPriority(String priority){this.priority=priority;}
public String getDueDate(){return dueDate;}
public void setDueDate(String dueDate){this.dueDate=dueDate;}
public int getUserId(){return userId;}
public void setUserId(int userId){this.userId=userId;}
public User getCreatedBy(){return createdBy;}
public void setCreatedBy(User createdBy){this.createdBy=createdBy;if(createdBy!=null)this.userId=createdBy.getId();}
}

