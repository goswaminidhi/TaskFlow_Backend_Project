package com.TaskFlow.controller;

import com.TaskFlow.dto.ChangePasswordRequest;
import com.TaskFlow.service.ChangePasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class ChangePasswordController {

    @Autowired
    private ChangePasswordService changePasswordService;

@PutMapping("/change-password")
public ResponseEntity<String> changePassword(@RequestBody ChangePasswordRequest request) {
    changePasswordService.changePassword(
            request.getUserEmail(),
            request.getCurrentPassword(),
            request.getNewPassword()
    );
    return ResponseEntity.ok("Password changed successfully");
}

}
