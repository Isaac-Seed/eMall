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

}
