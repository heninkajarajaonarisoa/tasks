package org.example.tasksspring.controller;

import org.example.tasksspring.model.Task;
import org.example.tasksspring.model.User;
import org.example.tasksspring.service.userService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class userController {
    private userService userService;

    public userController(userService userService) {
        this.userService = userService;
    }

    @GetMapping("/Users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/Users/{id}/tasks")
    public List<Task> getTasks(@PathVariable Integer id) {
        return userService.getTasks(id);
    }

    @PostMapping("/Users")
    public User addUser(@RequestBody User user) {
        return userService.addUser(user);
    }
}
