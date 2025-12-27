package com.examly.springapp.controller;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

@Autowired
private UserService userService;

@PostMapping
public ResponseEntity<User> addUser(@RequestBody User user){
return new ResponseEntity<>(userService.createUser(user),HttpStatus.CREATED);
}

@GetMapping
public ResponseEntity<List<User>> getAllUsers(){
List<User> users=userService.getAllUsers();
if(users==null||users.isEmpty()){
return ResponseEntity.noContent().build();
}
return ResponseEntity.ok(users);
}

@GetMapping("/{id}")
public ResponseEntity<User> getUserById(@PathVariable int id){
User user=userService.getUserById(id);
if(user==null){
return ResponseEntity.notFound().build();
}
return ResponseEntity.ok(user);
}

@PutMapping("/{id}")
public ResponseEntity<User> updateUser(@PathVariable int id,@RequestBody User user){
User updated=userService.updateUser(id,user);
if(updated==null){
return ResponseEntity.notFound().build();
}
return ResponseEntity.ok(updated);
}

@GetMapping("/page/{pageNumber}/{pageSize}")
public ResponseEntity<Map<String,Object>> getUsersWithPagination(@PathVariable int pageNumber,@PathVariable int pageSize){
Pageable pageable=PageRequest.of(pageNumber,pageSize);
Page<User> page=userService.getUsersWithPagination(pageable);
Map<String,Object> response=new HashMap<>();
response.put("content",page.getContent());
response.put("totalElements",page.getTotalElements());
response.put("totalPages",page.getTotalPages());
response.put("pageable",page.getPageable());
return ResponseEntity.ok(response);
}

@GetMapping("/role/{role}")
public ResponseEntity<List<User>> getUsersByRole(@PathVariable String role){
List<User> users=userService.getUsersByRole(role);
if(users==null||users.isEmpty()){
return ResponseEntity.noContent().build();
}
return ResponseEntity.ok(users);
}
}

