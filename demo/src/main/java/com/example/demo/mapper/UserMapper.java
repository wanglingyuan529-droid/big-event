package com.example.demo.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.example.demo.pojo.User;

@Mapper
public interface UserMapper {
    @Select("""
            SELECT id, username, password, nickname, email, user_pic AS userPic,
                   create_time AS createTime, update_time AS updateTime
            FROM user
            WHERE username = #{username}
            """)
    User findByUsername(@Param("username") String username);

    @Insert("""
            INSERT INTO user (username, password, create_time, update_time)
            VALUES (#{username}, #{passwordHash}, NOW(), NOW())
            """)
    void insert(@Param("username") String username, @Param("passwordHash") String passwordHash);
}
