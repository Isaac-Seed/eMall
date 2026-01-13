package com.project.platform.mapper;

import com.project.platform.entity.Shop;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

public interface ShopMapper {

    /**
     * 分页模糊查询
     * @param offset
     * @param pageSize
     * @param query
     * @return
     */
    List<Shop> queryPage(@Param("offset") Integer offset,
                         @Param("pageSize") Integer pageSize,
                         @Param("query") Map<String, Object> query);

    /**
     * 查询总数
     * @param query
     * @return
     */
    int queryCount(@Param("query") Map<String, Object> query);

    /**
     * 查询全部
     * @return
     */
    @Select("select * from shop")
    List<Shop> list();

    /**
     * 根据 用户名 查询
     * @param username
     * @return
     */
    @Select("select * from shop where username = #{username}")
    Shop selectByUsername(String username);

    /**
     * 根据 店铺名 查询
     * @param username
     * @return
     */
    @Select("select * from shop where name = #{name}")
    Shop selectByName(String username);

    /**
     * 根据 唯一 ID 查询
     * @param id
     * @return
     */
    @Select("select * from shop where id = #{id}")
    Shop selectById(Integer id);

    /**
     * 根据 电话号码 查询
     * @param tel
     * @return
     */
    @Select("select * from shop where tel = #{tel}")
    Shop selectByTel(String tel);

    /**
     * 新增店铺
     * @param shop
     * @return
     */
    int insert(Shop shop);

    /**
     * 按 id 更新店铺信息
     * @param shop
     * @return
     */
    int updateById(Shop shop);

    /**
     * 按 id 删除店铺（支持对多个店铺操作）
     * @param ids
     * @return
     */
    boolean removeByIds(List<Integer> ids);

}
