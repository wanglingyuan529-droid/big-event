package com.example.sb.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RegisterDTO(
        @NotBlank(message = "用户名不能为空") @Pattern(regexp = "\\S{5,16}", message = "用户名须为 5–16 个非空白字符") String username,
        @NotBlank(message = "密码不能为空") @Pattern(regexp = "\\S{5,16}", message = "密码须为 5–16 个非空白字符") String password) {
}