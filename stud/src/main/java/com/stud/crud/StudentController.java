package com.stud.crud;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class StudentController {

    private Map<Integer, User> userMap = new HashMap<>();

    // CREATE - Add User
    @PostMapping
    public String addUser(@RequestBody User user) {
        userMap.put(user.getId(), user);
        return "User added successfully";
    }

    // READ - Get All Users
    @GetMapping
    public Collection<User> getAllUsers() {
        return userMap.values();
    }

    // READ - Get User by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return userMap.get(id);
    }

    // UPDATE - Update User
    @PutMapping("/{id}")
    public String updateUser(@PathVariable int id,
                             @RequestBody User user) {
        userMap.put(id, user);
        return "User updated successfully";
    }

    // DELETE - Delete User
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        userMap.remove(id);
        return "User deleted successfully";
    }
}
