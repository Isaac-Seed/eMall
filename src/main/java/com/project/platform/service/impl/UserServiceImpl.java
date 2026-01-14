package com.project.platform.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.dto.RetrievePasswordDTO;
import com.project.platform.dto.UpdatePasswordDTO;
import com.project.platform.entity.User;
import com.project.platform.exception.CustomException;
import com.project.platform.mapper.UserMapper;
import com.project.platform.service.UserService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    @Value("${resetPassword}")
    private String resetPassword;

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
        page.setList(userMapper.queryPage(
                (pageNum - 1) * pageSize,
                pageSize,
                query)
        );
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
        //  初始钱包为空
        user.setBalance(0.0f);
        //  执行插入
        user.setCreateTime(LocalDateTime.now());
        //  没有密码则使用默认值
        if(user.getPassword() == null)
            user.setPassword(resetPassword);
        userMapper.insert(user);
    }

    /**
     * 按 id 更新用户信息
     * @param user
     * @return
     */
    //  TODO: 最好直接改名成 update
    @Override
    public void updateById(User user) {
        //  判断用户是否存在
        if(userMapper.selectById(user.getId()) == null)
            throw new CustomException("User to update doesn't exist!");
        //  判断新用户名是否重名
        checkName(user);
        userMapper.updateById(user);
    }

    /**
     * 按 id 删除用户（支持对多个用户操作）
     * @param ids
     * @return
     */
    @Override
    public void removeByIds(List<Integer> ids) {
        userMapper.removeByIds(ids);
    }

    @Override
    public CurrentUserDTO login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if(user == null || !user.getPassword().equals(password)) {
            throw new CustomException("用户名或密码错误");
        }
        if(user.getStatus().equals("禁用")) {
            throw new CustomException("用户已禁用，新注册的用户请等待管理员审核");
        }
        CurrentUserDTO currentUserDTO = new CurrentUserDTO();
        BeanUtils.copyProperties(user, currentUserDTO);
        return currentUserDTO;
    }

    @Override
    public void register(JSONObject data) {
        User user = new User();
        user.setUsername(data.getString("username"));
        user.setPassword(data.getString("password"));
        user.setNickname(data.getString("nickname"));
        user.setAvatarUrl(data.getString("avatarUrl"));
        user.setCreateTime(LocalDateTime.now());
        user.setStatus("启用");
        insert(user);
    }

    @Override
    public void updateCurrentUserInfo(CurrentUserDTO currentUserDTO) {
        User user = userMapper.selectById(currentUserDTO.getId());
        user.setId(currentUserDTO.getId());
        user.setNickname(currentUserDTO.getNickname());
        user.setAvatarUrl(currentUserDTO.getAvatarUrl());
        user.setTel(currentUserDTO.getTel());
        user.setEmail(currentUserDTO.getEmail());
        updateById(user);
    }

    /**
     * 更新密码（用户操作）
     * @param updatePassword
     */
    @Override
    public void updateCurrentUserPassword(UpdatePasswordDTO updatePassword) {
        User user = userMapper.selectById(CurrentUserThreadLocal.getCurrentUser().getId());
        if(!user.getPassword().equals(updatePassword.getOldPassword())){
            throw new CustomException("old password incorrect!");
        }
        user.setPassword(updatePassword.getNewPassword());
        updateById(user);
    }

    /**
     * 重置密码（管理员操作）
     * @param id
     */
    @Override
    public void resetPassword(Integer id) {
        User user = userMapper.selectById(id);
        user.setPassword(resetPassword);
        userMapper.updateById(user);
    }

    /**
     * 找回密码
     * @param retrievePasswordDTO
     */
    @Override
    public void retrievePassword(RetrievePasswordDTO retrievePasswordDTO) {
        //  手机号找回
        User user = userMapper.selectByTel(retrievePasswordDTO.getTel());
        if(user == null){
            throw new CustomException("tel number doesn't exist!");
        }
        //  "code" 为验证码，后续可以添加对应逻辑
        user.setPassword(retrievePasswordDTO.getPassword());
        userMapper.updateById(user);
    }

    /**
     * 充值
     *
     * @param userId
     * @param amount
     */

    public void topUp(Integer userId, Float amount) {
        User user = selectById(userId);
        user.setBalance(user.getBalance() + amount);
        userMapper.updateById(user);
    }

    /**
     * 消费
     *
     * @param userId
     * @param amount
     */
    public void consumption(Integer userId, Float amount) {
        User user = selectById(userId);
        user.setBalance(user.getBalance() - amount);
        if (user.getBalance() < 0) {
            throw new CustomException("余额不足");
        }
        userMapper.updateById(user);
    }

    /**
     * 判断是否已经存在
     * @param user
     */
    private void check(User user){
        User legacy = userMapper.selectById(user.getId());
        if(legacy != null && legacy.getId().equals(user.getId())){
            throw new CustomException("User already exists!");
        }
    }

    /**
     * 判断是否重名
     * @param user
     */
    private void checkName(User user){
        User legacy = userMapper.selectByUsername(user.getUsername());
        if(legacy != null && legacy.getId().intValue() != user.getId().intValue()){
            throw new CustomException("Username already exist!");
        }
    }

}
