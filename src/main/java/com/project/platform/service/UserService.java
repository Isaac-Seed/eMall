package com.project.platform.service;

import com.project.platform.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

public interface UserService extends CommonService {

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

}
