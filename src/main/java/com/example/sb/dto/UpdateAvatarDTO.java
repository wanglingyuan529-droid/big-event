package com.example.sb.dto;

import jakarta.validation.constraints.*;

public record UpdateAvatarDTO(
        @NotBlank @Size(max = 128) @Pattern(regexp = "/uploads/[A-Za-z0-9_-]+\\.(png|jpg)", message = "请填写上传返回的本地图片地址") String avatarUrl) {
}