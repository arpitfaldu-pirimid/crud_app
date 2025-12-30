package com.example.demo.Service;

import com.example.demo.Entity.Loan;
import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findUserById(Long uid) {
        return userRepository.findById(uid).orElse(null);
    }

    public List<User> getallUsers() {
        return userRepository.findAll();
    }

    public List<Loan> getLoansOfUser(Long uid) {
        User user = userRepository.findById(uid).orElse(null);
        return user.getLoans();
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(Long uid, User updatedUser) {
        User existingUser = userRepository.findById(uid).orElse(null);
        if (existingUser == null) {
            return null;
        }
        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        return userRepository.save(existingUser);
    }

    public void deleteUser(Long uid) {
        userRepository.deleteById(uid);
    }

}