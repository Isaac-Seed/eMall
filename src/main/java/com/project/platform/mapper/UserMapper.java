package com.project.platform.mapper;

import com.project.platform.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface UserMapper {

    /**
     * 分页模糊查询
     * @param offset
     * @param pageSize
     * @param query
     * @return
     */
    List<User> queryPage(@Param("offset")   Integer offset,
                         @Param("pageSize") Integer pageSize,
                         @Param("query")    Map<String, Object> query);

    /**
     * 查询总数
     * @param query
     * @return
     */
    int queryCount(@Param("query") Map<String, Object> query);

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

    /**
     * 按 id 删除用户（支持对多个用户操作）
     * @param ids
     * @return
     */
    boolean removeByIds(List<Integer> ids);

}
