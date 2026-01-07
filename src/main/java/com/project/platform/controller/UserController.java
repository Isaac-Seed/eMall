package com.project.platform.controller;

import com.project.platform.entity.User;
import com.project.platform.service.UserService;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HandlerMapping;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;
    @Autowired
    private HandlerMapping resourceHandlerMapping;


    @GetMapping("list")
    public ResponseVO<List<User>> list() {
        return ResponseVO.ok(userService.list());
    }

    /**
     * 根据 用户名 查询
     * @param username
     * @return
     */
    @GetMapping("selectByUsername/{username}")
    public ResponseVO<User> selectByUsername(@PathVariable("username") String username){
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

    /**
     * 新增用户
     * @param user
     * @return
     */
    @PostMapping("add")
    public ResponseVO add(@RequestBody User user){
        userService.insert(user);
        return ResponseVO.ok();
    }

    /**
     * 按 id 更新用户信息
     * @param user
     * @return
     */
    @PutMapping("update")
    public ResponseVO update(@RequestBody User user){
        userService.updateById(user);
        return ResponseVO.ok();
    }

}
