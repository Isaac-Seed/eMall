package com.project.platform.controller;

import com.project.platform.entity.User;
import com.project.platform.service.UserService;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;


    @GetMapping("list")
    public ResponseVO<List<User>> list() {
        return ResponseVO.ok(userService.list());
    }

    /**
     * 根据 用户名 查询
     * @param username
     * @return
     */
    @GetMapping("selectByUserName/{username}")
    public ResponseVO<User> selectByUserName(@PathVariable("username") String username){
        return ResponseVO.ok(userService.selectByUsername(username));
    }

    /**
     * 根据 唯一 ID 查询
     * @param id
     * @return
     */
    @GetMapping("selectById/{id}")
    public ResponseVO<User> selectById(@PathVariable("id") Integer id){
        return ResponseVO.ok(userService.selectById(id));
    }

    /**
     * 根据 电话号码 查询
     * @param tel
     * @return
     */
    @GetMapping("selectByTel/{tel}")
    public ResponseVO<User> selectByTel(@PathVariable("tel") String tel){
        return ResponseVO.ok(userService.selectByTel(tel));
    }


}
