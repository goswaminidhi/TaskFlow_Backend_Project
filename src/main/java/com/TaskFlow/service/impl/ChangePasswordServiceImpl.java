package com.TaskFlow.service.impl;


import com.TaskFlow.entity.User;
import com.TaskFlow.repository.UserRepository;
import com.TaskFlow.service.ChangePasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class ChangePasswordServiceImpl implements ChangePasswordService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

@Override
public void changePassword(String email, String oldPassword, String newPassword) {
    if (oldPassword == null || newPassword == null) {
        throw new IllegalArgumentException("Old and new passwords must not be null");
    }

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

    if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
        throw new IllegalArgumentException("Old password is incorrect");
    }

    user.setPassword(passwordEncoder.encode(newPassword));
    userRepository.save(user);
}
}
