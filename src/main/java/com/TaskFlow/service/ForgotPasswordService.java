package com.TaskFlow.service;

public interface ForgotPasswordService {
    public boolean sendOtp(String email);
    public boolean verifyOtp(String email, String otp);
    public boolean resetPassword(String email, String newPassword);
}
