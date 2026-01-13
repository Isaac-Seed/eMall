package com.project.platform.service;

import com.project.platform.entity.ProductType;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

public interface ProductTypeService {

    PageVO<ProductType> page(Map<String, Object> query,
                             Integer pageNum,
                             Integer pageSize);

    ProductType selectById(Integer id);

    ProductType selectByName(String name);

    List<ProductType> list();

    void insert(ProductType pt);

    void updateById(ProductType pt);

    void removeByIds(List<Integer> id);

}
