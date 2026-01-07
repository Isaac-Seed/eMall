package com.project.platform.mapper;

import com.project.platform.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserMapper {

    /**
     * 查询全部
     * @return
     */
    @Select("select * from user")
    List<User> list();

    /**
     * 根据 用户名 查询
     * @param username
     * @return
     */
    @Select("select * from user where username = #{username}")
    //  @Select("select * from user where username like concat('%',#{username},'%')")
    User selectByUsername(String username);

    /**
     * 根据 唯一 ID 查询
     * @param id
     * @return
     */
    @Select("select * from user where id = #{id}")
    User selectById(Integer id);

    /**
     * 根据 电话号码 查询
     * @param tel
     * @return
     */
    @Select("select * from user where tel = #{tel}")
    User selectByTel(String tel);

    /**
     * 新增用户
     * @param user
     * @return
     */
    int insert(User user);

    /**
     * 按 id 更新用户信息
     * @param user
     * @return
     */
    int updateById(User user);

}
