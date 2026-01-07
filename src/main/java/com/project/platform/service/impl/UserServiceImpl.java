package com.project.platform.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.dto.RetrievePasswordDTO;
import com.project.platform.dto.UpdatePasswordDTO;
import com.project.platform.entity.User;
import com.project.platform.exception.CustomException;
import com.project.platform.mapper.UserMapper;
import com.project.platform.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;


    @Override
    public List<User> list() {
        return userMapper.list();
    }

    /**
     * 根据 用户名 查询
     * @param username
     * @return
     */
    @Override
    public User selectByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    /**
     * 根据 唯一 ID 查询
     * @param id
     * @return
     */
    @Override
    public User selectById(Integer id) {
        return userMapper.selectById(id);
    }

    /**
     * 根据 电话号码 查询
     * @param tel
     * @return
     */
    @Override
    public User selectByTel(String tel) {
        return userMapper.selectByTel(tel);
    }

    /**
     * 新增用户
     * @param user
     * @return
     */
    @Override
    public void insert(User user) {
        //  判断用户是否重名
        checkName(user);
        //  执行插入
        user.setCreateTime(LocalDateTime.now());
        userMapper.insert(user);
    }

    /**
     * 按 id 更新用户信息
     * @param user
     * @return
     */
    @Override
    public void updateById(User user) {
        User legacy = userMapper.selectByUsername(user.getUsername());
        //  若与自己重名，则继续执行逻辑
        check(user);
        userMapper.updateById(user);
    }

    @Override
    public CurrentUserDTO login(String username, String password) {
        return null;
    }

    @Override
    public void register(JSONObject data) {

    }

    @Override
    public void updateCurrentUserInfo(CurrentUserDTO currentUserDTO) {

    }

    @Override
    public void updateCurrentUserPassword(UpdatePasswordDTO updatePassword) {

    }

    @Override
    public void resetPassword(Integer id) {

    }

    @Override
    public void retrievePassword(RetrievePasswordDTO retrievePasswordDTO) {

    }

    /**
     * 判断用户是否已经存在
     * @param user
     */
    private void check(User user){
        User legacy = userMapper.selectById(user.getId());
        if(legacy != null && legacy.getId().equals(user.getId())){
            throw new CustomException("User already exists!");
        }
    }

    /**
     * 判断用户是否重名
     * @param user
     */
    private void checkName(User user){
        User legacy = userMapper.selectByUsername(user.getUsername());
        if(legacy != null && legacy.getId().intValue() != user.getId().intValue()){
            throw new CustomException("Username already exist!");
        }
    }

}
