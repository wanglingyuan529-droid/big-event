package com.example.sb.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginDTO(
        @NotBlank(message = "请输入用户名") @Size(max = 20) String username,
        @NotBlank(message = "请输入密码") @Size(max = 16) String password) {
}