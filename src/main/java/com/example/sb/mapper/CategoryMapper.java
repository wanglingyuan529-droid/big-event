package com.example.sb.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.sb.entity.Category;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface CategoryMapper extends BaseMapper<Category> {
    @Select("SELECT COUNT(*) FROM article WHERE category_id = #{id}")
    long countArticles(@Param("id") Long id);
}