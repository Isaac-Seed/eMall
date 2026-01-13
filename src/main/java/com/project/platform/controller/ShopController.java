package com.project.platform.controller;

import com.project.platform.entity.Shop;
import com.project.platform.service.ShopService;
import com.project.platform.vo.PageVO;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/shop")
public class ShopController {

    @Resource
    private ShopService shopService;

    /**
     * 分页模糊查询
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("page")
    public ResponseVO<PageVO<Shop>> page(@RequestParam Map<String, Object> query,
                                         @RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "10") Integer pageSize)
    {
        PageVO<Shop> page = shopService.page(query, pageNum, pageSize);
        return ResponseVO.ok(page);
    }

    @GetMapping("list")
    public ResponseVO<List<Shop>> list() {
        return ResponseVO.ok(shopService.list());
    }

    /**
     * 根据 用户名 查询
     * @param username
     * @return
     */
    @GetMapping("selectByUsername/{username}")
    public ResponseVO<Shop> selectByUsername(@PathVariable("username") String username){
        return ResponseVO.ok(shopService.selectByUsername(username));
    }

    /**
     * 根据 用户名 查询
     * @param name
     * @return
     */
    @GetMapping("selectByName/{name}")
    public ResponseVO<Shop> selectByName(@PathVariable("name") String name){
        return ResponseVO.ok(shopService.selectByName(name));
    }

    /**
     * 根据 唯一 ID 查询
     * @param id
     * @return
     */
    @GetMapping("selectById/{id}")
    public ResponseVO<Shop> selectById(@PathVariable("id") Integer id){
        return ResponseVO.ok(shopService.selectById(id));
    }

    /**
     * 根据 电话号码 查询
     * @param tel
     * @return
     */
    @GetMapping("selectByTel/{tel}")
    public ResponseVO<Shop> selectByTel(@PathVariable("tel") String tel){
        return ResponseVO.ok(shopService.selectByTel(tel));
    }

    /**
     * 新增店铺
     * @param shop
     * @return
     */
    @PostMapping("add")
    public ResponseVO add(@RequestBody Shop shop){
        shopService.insert(shop);
        return ResponseVO.ok();
    }

    /**
     * 按 id 更新店铺信息
     * @param shop
     * @return
     */
    @PutMapping("update")
    public ResponseVO update(@RequestBody Shop shop){
        shopService.updateById(shop);
        return ResponseVO.ok();
    }

    /**
     * 按 id 删除店铺（支持对多个店铺操作）
     * @param ids
     * @return
     */
    @DeleteMapping("delBatch")
    public ResponseVO delBatch(@RequestBody List<Integer> ids){
        shopService.removeById(ids);
        return ResponseVO.ok();
    }

}
