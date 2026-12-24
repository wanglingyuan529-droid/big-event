package com.example.sb.service;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.example.sb.dto.CategoryDTO;
import com.example.sb.entity.Category;
import com.example.sb.exception.BizException;
import com.example.sb.mapper.CategoryMapper;
import com.example.sb.util.UserContext;
import org.springframework.stereotype.Service;

@Service
public class CategoryService extends ServiceImpl<CategoryMapper, Category> {
    public void addCategory(CategoryDTO dto) {
        Long myId = UserContext.get();
        long count = lambdaQuery()
                .eq(Category::getCreatedBy, myId)
                .eq(Category::getCategoryName, dto.categoryName())
                .count();
        if (count > 0)
            throw new BizException("分类名称已存在");

        Category row = new Category();
        row.setCategoryName(dto.categoryName());
        row.setCategoryAlias(dto.categoryAlias());
        row.setCreatedBy(myId);
        if (!save(row))
            throw new BizException("分类保存失败");
    }
}