package com.project.platform.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.dto.RetrievePasswordDTO;
import com.project.platform.dto.UpdatePasswordDTO;
import com.project.platform.entity.User;
import com.project.platform.exception.CustomException;
import com.project.platform.mapper.UserMapper;
import com.project.platform.service.UserService;
import com.project.platform.vo.PageVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    /**
     * 分页模糊查询
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    @Override
    public PageVO<User> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<User> page = new PageVO<User>();
        //  获取列表数据
        List<User> list = userMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        page.setList(list);
        //  获取分页总数
        page.setTotal(userMapper.queryCount(query));
        return page;
    }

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
        //  user.setCreateTime(LocalDateTime.now());
        userMapper.insert(user);
    }

    /**
     * 按 id 更新用户信息
     * @param user
     * @return
     */
    @Override
    public void updateById(User user) {
        //  判断用户是否存在
        if(userMapper.selectById(user.getId()) == null)
            throw new CustomException("User to update doesn't exist!");
        //  判断新用户名是否重名
        check(user);
        userMapper.updateById(user);
    }

    /**
     * 按 id 删除用户（支持对多个用户操作）
     * @param ids
     * @return
     */
    @Override
    public void removeById(List<Integer> ids) {
        userMapper.removeById(ids);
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
