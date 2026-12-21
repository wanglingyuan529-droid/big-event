package com.example.sb.dto;

import jakarta.validation.constraints.*;

public record UpdatePwdDTO(
        @NotBlank @Pattern(regexp = "\\S{5,16}", message = "旧密码格式不正确") String oldPwd,
        @NotBlank @Pattern(regexp = "\\S{5,16}", message = "新密码需为 5 到 16 个非空白字符") String newPwd,
        @NotBlank(message = "请再次输入新密码") String rePwd) {
}