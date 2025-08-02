package com.TaskFlow.service;

public interface OtpService {
    public String  generateOtp(String email);


    public boolean verifyOtp(String email, String inputOtp);
}
