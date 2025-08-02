package com.TaskFlow.service;

public interface PasswordService {
    boolean changePassword(String email, String oldPassword, String newPassword);
}
