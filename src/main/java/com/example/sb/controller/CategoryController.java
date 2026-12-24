package com.example.sb.controller;

import com.example.sb.dto.*;
import com.example.sb.service.CategoryService;
import com.example.sb.util.Result;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/category")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public Result<Void> add(@RequestBody @Validated(AddGroup.class) CategoryDTO dto) {
        categoryService.addCategory(dto);
        return Result.ok();
    }
}