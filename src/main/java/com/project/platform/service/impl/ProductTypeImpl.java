package com.project.platform.service.impl;

import com.project.platform.entity.ProductType;
import com.project.platform.exception.CustomException;
import com.project.platform.mapper.ProductTypeMapper;
import com.project.platform.service.ProductTypeService;
import com.project.platform.vo.PageVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProductTypeImpl implements ProductTypeService {

    @Resource
    private ProductTypeMapper ptMapper;

    @Override
    public PageVO<ProductType> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<ProductType> page = new PageVO<ProductType>();
        //  获取列表数据
        page.setList(ptMapper.queryPage(
                (pageNum - 1) * pageSize,
                pageSize,
                query)
        );
        //  获取分页总数
        page.setTotal(ptMapper.queryCount(query));
        return page;
    }

    @Override
    public ProductType selectById(Integer id) {
        return ptMapper.selectById(id);
    }

    @Override
    public ProductType selectByName(String name) {
        return ptMapper.selectByName(name);
    }

    @Override
    public List<ProductType> list() {
        return ptMapper.list();
    }

    @Override
    public void insert(ProductType pt) {
        checkName(pt);
        ptMapper.insert(pt);
    }

    @Override
    public void updateById(ProductType pt) {
        checkName(pt);
        ptMapper.updateById(pt);
    }

    @Override
    public void removeByIds(List<Integer> id) {
        ptMapper.removeByIds(id);
    }

    /**
     * 判断是否已经存在
     * @param pt
     */
    private void check(ProductType pt){
        ProductType legacy = ptMapper.selectById(pt.getId());
        if(legacy != null && legacy.getId().equals(pt.getId())){
            throw new CustomException("Product type already exists!");
        }
    }

    /**
     * 判断是否重名
     * @param pt
     */
    private void checkName(ProductType pt){
        ProductType legacy = ptMapper.selectByName(pt.getName());
        if(legacy != null && legacy.getId().intValue() != pt.getId().intValue()){
            throw new CustomException("Name already exist!");
        }
    }

}
