package com.TaskFlow.service;

public interface ChangePasswordService {
    void changePassword(String userEmail, String currentPassword, String newPassword);

}
