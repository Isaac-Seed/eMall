package com.project.platform.controller;

import com.project.platform.entity.User;
import com.project.platform.service.UserService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HandlerMapping;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;
    @Autowired
    private HandlerMapping resourceHandlerMapping;

    /**
     * 分页模糊查询
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("page")
    public ResponseVO<PageVO<User>> page(@RequestParam Map<String, Object> query,
                                         @RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "10") Integer pageSize)
    {
        PageVO<User> page = userService.page(query, pageNum, pageSize);
        return ResponseVO.ok(page);
    }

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

    /**
     * 按 id 删除用户（支持对多个用户操作）
     * @param ids
     * @return
     */
    @DeleteMapping("delBatch")
    public ResponseVO delBatch(@RequestBody List<Integer> ids){
        userService.removeByIds(ids);
        return ResponseVO.ok();
    }

    @PostMapping("/topUp/{amount}")
    public ResponseVO topUp(@PathVariable Float amount) {
        Integer userId = CurrentUserThreadLocal.getCurrentUser().getId();
        userService.topUp(userId, amount);
        return ResponseVO.ok();
    }

}
