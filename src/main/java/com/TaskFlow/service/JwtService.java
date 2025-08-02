package com.TaskFlow.service;

import com.TaskFlow.entity.User;
import io.jsonwebtoken.Claims;

import java.util.function.Function;

public interface JwtService {
    public String generateToken(User user);
    public String extractUsername(String token);
    public boolean validateToken(String token, User user);
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver);

}
