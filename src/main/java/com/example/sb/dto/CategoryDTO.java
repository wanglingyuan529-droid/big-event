package com.example.sb.dto;

import jakarta.validation.constraints.*;

public record CategoryDTO(
        @Null(groups = AddGroup.class, message = "新增时请省略编号") @NotNull(groups = UpdateGroup.class, message = "更新时缺少分类编号") @Positive Long id,
        @NotBlank @Pattern(regexp = "\\S{1,10}", message = "分类名需为 1 到 10 个非空白字符") String categoryName,
        @NotBlank @Pattern(regexp = "\\S{1,10}", message = "别名需为 1 到 10 个非空白字符") String categoryAlias) {
}