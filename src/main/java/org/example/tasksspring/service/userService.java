package org.example.tasksspring.service;

import org.example.tasksspring.model.Task;
import org.example.tasksspring.model.User;
import org.example.tasksspring.repository.userRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userService {
    private userRepository userRepository;
    public void setUserRepository(userRepository userRepository) {
        this.userRepository = userRepository;
    }
    public List<User> getAllUsers() {
        userRepository.getAllUsers();
        return null;
    }

    public List<Task> getUserTaskByHisId(Integer id) {

    }

    public User addUser(User user) {
        return  userRepository.addUser(user);
    }

    public List<Task> getTasks(Integer id) {
        return userRepository.getUserTasksByHisId(id);
    }
}
