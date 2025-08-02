package com.TaskFlow.service.impl;

import com.TaskFlow.service.OtpService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class OtpServiceImpl implements OtpService {
    private Map<String, String> otpStorage = new HashMap<>();

    public String generateOtp(String email) {
        String otp = String.valueOf(new Random().nextInt(999999)); // 6 digit OTP
        otpStorage.put(email, otp);
        return otp;
    }

    public boolean verifyOtp(String email, String enteredOtp) {
        String validOtp = otpStorage.get(email);
        if (validOtp != null && validOtp.equals(enteredOtp)) {
            otpStorage.remove(email);
            return true;
        }
        return false;
    }
}
