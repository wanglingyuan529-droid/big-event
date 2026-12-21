package com.example.sb.dto;

import jakarta.validation.constraints.*;

public record UserDTO(
        @NotNull(groups = UpdateGroup.class, message = "缺少用户编号") @Positive Long id,
        @NotBlank(message = "昵称不能为空") @Pattern(regexp = "\\S{1,10}", message = "昵称需为 1 到 10 个非空白字符") String nickname,
        @NotBlank(message = "邮箱不能为空") @Email(message = "邮箱格式不正确") @Size(max = 128) String email) {
}