// user-service/src/main/java/com/example/userservice/controller/UserController.java

package com.example.userservice.controller;

import com.example.common.model.Result;
import com.example.common.util.JwtUtil; // ← 注意导入的是新的 JwtUtil
import com.example.userservice.entity.User;
import com.example.userservice.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;
    private final JwtUtil jwtUtil; // ← 注入

    public UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public Result<User> register(@RequestParam String username,
                                 @RequestParam String password,
                                 @RequestParam String email) {
        User user = userService.register(username, password, email);
        return Result.success(user);
    }

    @PostMapping("/login")
    public Result<Map<String, String>> login(@RequestParam String username,
                                             @RequestParam String password) {
        User user = userService.login(username, password);

        // 生成 JWT Token（使用新 JwtUtil）
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("username", user.getUsername());
        String token = jwtUtil.generateToken(claims, user.getUsername());

        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("username", user.getUsername());

        return Result.success(response);
    }

    @GetMapping("/info/{id}")
    public Result<User> getUserInfo(@PathVariable Long id) {
        User user = userService.findById(id);
        return Result.success(user);
    }
}