package com.exam.proctoring.controller;

import com.exam.proctoring.entity.User;
import com.exam.proctoring.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private AuthService service;

    // LOGIN
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> req) {

        User user = service.login(req.get("email"), req.get("password"));

        Map<String, Object> res = new HashMap<>();
        res.put("user", user);

        return res;
    }

    // REGISTER (NEW)
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }
 }