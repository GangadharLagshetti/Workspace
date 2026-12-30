package com.cfs.login.service;

import com.cfs.login.model.User;
import com.cfs.login.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
	
	
	
    @Autowired
    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Create or Update User
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Get All Users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get User by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // Delete User by ID
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    public List<String> fetchUserRightsByUsername(String username) {
        // Fetch screen IDs or permissions based on the username
    	System.out.println("the allaa ::");
        return userRepository.findRightsByUsername(username); // Replace with your logic
    }

    // Update User if exists
    public User updateUser(Long id, User userDetails) {
        if (userRepository.existsById(id)) {
            //userDetails.setId(id);
            return userRepository.save(userDetails);
        }
        return null;
    }

    public void registerUser(User user) throws Exception {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new Exception("Username already exists!");
        }
        // Never trust an id or role sent by the client
        user.setId(null);
        user.setRoles(null);
        // Encrypt password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);  
    }
}