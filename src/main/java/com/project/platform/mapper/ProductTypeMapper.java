package com.project.platform.mapper;

import com.project.platform.entity.ProductType;
import com.project.platform.entity.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

public interface ProductTypeMapper {

    /**
     * 分页模糊查询
     * @param offset
     * @param pageSize
     * @param query
     * @return
     */
    List<ProductType> queryPage(@Param("offset")   Integer offset,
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
    @Select("select * from product_type")
    List<ProductType> list();

    /**
     * 根据 产品名 查询
     * @param name
     * @return
     */
    @Select("select * from product_type where name = #{name}")
    ProductType selectByName(String name);

    /**
     * 根据 唯一 ID 查询
     * @param id
     * @return
     */
    @Select("select * from product_type where id = #{id}")
    ProductType selectById(Integer id);

    /**
     * 新增产品种类
     * @param pt
     * @return
     */
    int insert(ProductType pt);

    /**
     * 按 id 更新产品种类信息
     * @param pt
     * @return
     */
    int updateById(ProductType pt);

    /**
     * 按 id 删除产品种类（支持对多个产品种类操作）
     * @param ids
     * @return
     */
    boolean removeByIds(List<Integer> ids);

}
