package com.project.platform.controller;

import com.project.platform.entity.ProductType;
import com.project.platform.service.ProductTypeService;
import com.project.platform.vo.PageVO;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/productType")
public class ProductTypeController {

    @Resource
    private ProductTypeService ptService;

    /**
     * 分页模糊查询
     * @param query
     * @param pageNum
     * @param pageSize
     * @return
     */
    @GetMapping("page")
    public ResponseVO<PageVO<ProductType>> page(@RequestParam Map<String, Object> query,
                                                @RequestParam(defaultValue = "1") Integer pageNum,
                                                @RequestParam(defaultValue = "10") Integer pageSize)
    {
        PageVO<ProductType> page = ptService.page(query, pageNum, pageSize);
        return ResponseVO.ok(page);
    }

    /**
     * 根据 产品名 查询
     * @param name
     * @return
     */
    @GetMapping("selectByName/{name}")
    public ResponseVO<ProductType> selectByName(@PathVariable("name") String name){
        return ResponseVO.ok(ptService.selectByName(name));
    }

    /**
     * 根据 唯一 ID 查询
     * @param id
     * @return
     */
    @GetMapping("selectById/{id}")
    public ResponseVO<ProductType> selectById(@PathVariable("id") Integer id){
        return ResponseVO.ok(ptService.selectById(id));
    }

    /**
     * 列表
     *
     * @return
     */
    @GetMapping("list")
    public ResponseVO<List<ProductType>> list() {
        return ResponseVO.ok(ptService.list());
    }

    /**
     * 新增产品
     * @param pt
     * @return
     */
    @PostMapping("add")
    public ResponseVO add(@RequestBody ProductType pt){
        ptService.insert(pt);
        return ResponseVO.ok();
    }

    /**
     * 按 id 更新产品信息
     * @param pt
     * @return
     */
    @PutMapping("update")
    public ResponseVO update(@RequestBody ProductType pt){
        ptService.updateById(pt);
        return ResponseVO.ok();
    }

    /**
     * 按 id 删除产品（支持对多个产品操作）
     * @param ids
     * @return
     */
    @DeleteMapping("delBatch")
    public ResponseVO delBatch(@RequestBody List<Integer> ids){
        ptService.removeByIds(ids);
        return ResponseVO.ok();
    }

}
