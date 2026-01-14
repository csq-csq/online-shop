// com.example.userservice.entity.User.java
package com.example.userservice.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password; // 存储 BCrypt 加密后的密码

    private String email;
    private String phone;

    private LocalDateTime createTime = LocalDateTime.now();
    private Integer status = 1; // 1: active, 0: disabled
}