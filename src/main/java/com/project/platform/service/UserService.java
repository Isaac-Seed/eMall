package com.project.platform.service;

import com.project.platform.entity.User;
import com.project.platform.vo.PageVO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

public interface UserService extends CommonService {

    /**
     * 分页模糊查询
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageVO<User> page(Map<String, Object> query,
                      Integer pageNum,
                      Integer pageSize);

    /**
     * 列表返回
     * @return
     */
    List<User> list();

    /**
     * 根据 用户名 查询
     * @param username
     * @return
     */
    User selectByUsername(String username);

    /**
     * 根据 唯一 ID 查询
     * @param id
     * @return
     */
    User selectById(Integer id);

    /**
     * 根据 电话号码 查询
     * @param tel
     * @return
     */
    User selectByTel(String tel);

    /**
     * 新增用户
     * @param user
     */
    void insert(User user);

    /**
     * 按 id 更新用户信息
     * @param user
     * @return
     */
    void updateById(User user);

    /**
     * 按 id 删除用户（支持对多个用户操作）
     * @param ids
     * @return
     */
    void removeByIds(List<Integer> ids);

    void topUp(Integer userId, Float amount);

    void consumption(Integer userId, Float amount);


}
