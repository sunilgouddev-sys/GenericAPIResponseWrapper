package com.vam.genai.genrespwrapper.service;

import com.vam.genai.genrespwrapper.entity.User;
import com.vam.genai.genrespwrapper.exception.UserNotFoundException;
import com.vam.genai.genrespwrapper.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements GenericService<User, Long> {
    
    @Autowired
    private UserRepository userRepository;

    // Generic service implementation
    @Override
    public Page<User> findAll(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public User update(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        
        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setDepartment(userDetails.getDepartment());
        
        return userRepository.save(user);
    }

    @Override
    public void deleteById(Long id) {
        if (!existsById(id)) {
            throw new UserNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return userRepository.existsById(id);
    }

    @Override
    public long count() {
        return userRepository.count();
    }

    // Legacy method names for backward compatibility
    public List<User> getAllUsers() {
        return findAll();
    }

    public Page<User> getAllUsers(Pageable pageable) {
        return findAll(pageable);
    }

    public Optional<User> getUserById(Long id) {
        return findById(id);
    }

    public User createUser(User user) {
        return save(user);
    }

    public User updateUser(Long id, User userDetails) {
        return update(id, userDetails);
    }

    public void deleteUser(Long id) {
        deleteById(id);
    }

    // Domain-specific methods
    public Page<User> getUsersByDepartment(String department, Pageable pageable) {
        return userRepository.findByDepartmentContainingIgnoreCase(department, pageable);
    }

    public List<User> getUsersByDepartment(String department) {
        return userRepository.findByDepartmentContainingIgnoreCase(department);
    }
}