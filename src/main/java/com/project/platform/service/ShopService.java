package com.project.platform.service;

import com.project.platform.entity.Shop;
import com.project.platform.entity.User;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

public interface ShopService extends CommonService {

    /**
     * 分页模糊查询
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    PageVO<Shop> page(Map<String, Object> query,
                      Integer pageNum,
                      Integer pageSize);

    /**
     * 列表返回
     * @return
     */
    List<Shop> list();

    /**
     * 根据 用户名 查询
     * @param username
     * @return
     */
    Shop selectByUsername(String username);

    /**
     * 根据 店铺名 查询
     * @param username
     * @return
     */
    Shop selectByName(String username);

    /**
     * 根据 唯一 ID 查询
     * @param id
     * @return
     */
    Shop selectById(Integer id);

    /**
     * 根据 电话号码 查询
     * @param tel
     * @return
     */
    Shop selectByTel(String tel);

    /**
     * 新增店铺
     * @param shop
     */
    void insert(Shop shop);

    /**
     * 按 id 更新店铺信息
     * @param shop
     * @return
     */
    void updateById(Shop shop);

    /**
     * 按 id 删除店铺（支持对多个店铺操作）
     * @param ids
     * @return
     */
    void removeById(List<Integer> ids);

}
