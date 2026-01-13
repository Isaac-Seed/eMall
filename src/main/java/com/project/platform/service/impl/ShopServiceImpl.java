package com.project.platform.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.dto.RetrievePasswordDTO;
import com.project.platform.dto.UpdatePasswordDTO;
import com.project.platform.entity.Shop;
import com.project.platform.exception.CustomException;
import com.project.platform.mapper.ShopMapper;
import com.project.platform.service.ShopService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class ShopServiceImpl implements ShopService {

    @Resource
    private ShopMapper shopMapper;

    @Value("${resetPassword}")
    private String resetPassword;

    @Override
    public PageVO<Shop> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<Shop> page = new PageVO<Shop>();
        //  获取列表数据
        page.setList(shopMapper.queryPage(
                (pageNum - 1) * pageSize,
                pageSize,
                query)
        );
        //  获取分页总数
        page.setTotal(shopMapper.queryCount(query));
        return page;
    }

    @Override
    public List<Shop> list() {
        return List.of();
    }

    @Override
    public Shop selectByUsername(String username) {
        return shopMapper.selectByUsername(username);
    }

    @Override
    public Shop selectByName(String name) { return shopMapper.selectByName(name); }

    @Override
    public CurrentUserDTO login(String username, String password) {
        Shop shop = shopMapper.selectByUsername(username);
        if(shop == null || !shop.getPassword().equals(password)) {
            throw new CustomException("用户名或密码错误");
        }
        if(shop.getStatus().equals("禁用")) {
            throw new CustomException("用户已禁用，新注册的用户请等待管理员审核");
        }
        CurrentUserDTO currentUserDTO = new CurrentUserDTO();
        BeanUtils.copyProperties(shop, currentUserDTO);
        return currentUserDTO;
    }

    @Override
    public void register(JSONObject data) {
        Shop shop = new Shop();
        shop.setUsername(data.getString("username"));
        shop.setPassword(data.getString("password"));
        shop.setNickname(data.getString("nickname"));
        shop.setAvatarUrl(data.getString("avatarUrl"));;
        shop.setAptitudeImgs(data.getString("aptitudeImgs"));
        shop.setName(data.getString("name"));
        shop.setCreateTime(LocalDateTime.now());
        shop.setStatus("禁用");   //  默认禁用，等待管理员审核
        insert(shop);
    }

    @Override
    public void updateCurrentUserInfo(CurrentUserDTO currentUserDTO) {
        Shop shop = shopMapper.selectById(currentUserDTO.getId());
        shop.setId(currentUserDTO.getId());
        shop.setNickname(currentUserDTO.getNickname());
        shop.setAvatarUrl(currentUserDTO.getAvatarUrl());
        shop.setTel(currentUserDTO.getTel());
        shop.setEmail(currentUserDTO.getEmail());
        updateById(shop);
    }

    @Override
    public void updateCurrentUserPassword(UpdatePasswordDTO updatePassword) {
        Shop shop = shopMapper.selectById(CurrentUserThreadLocal.getCurrentUser().getId());
        if(!shop.getPassword().equals(updatePassword.getOldPassword())){
            throw new CustomException("old password incorrect!");
        }
        shop.setPassword(updatePassword.getNewPassword());
        updateById(shop);
    }

    @Override
    public void resetPassword(Integer id) {
        Shop shop = shopMapper.selectById(id);
        shop.setPassword(resetPassword);
        shopMapper.updateById(shop);
    }

    @Override
    public void retrievePassword(RetrievePasswordDTO retrievePasswordDTO) {
        //  手机号找回
        Shop shop = shopMapper.selectByTel(retrievePasswordDTO.getTel());
        if(shop == null){
            throw new CustomException("tel number doesn't exist!");
        }
        //  "code" 为验证码，后续可以添加对应逻辑
        shop.setPassword(retrievePasswordDTO.getPassword());
        shopMapper.updateById(shop);
    }

    @Override
    public Shop selectById(Integer id) {
        return shopMapper.selectById(id);
    }

    @Override
    public Shop selectByTel(String tel) {
        return shopMapper.selectByTel(tel);
    }

    @Override
    public void insert(Shop shop) {
        checkName(shop);
        shop.setCreateTime(LocalDateTime.now());
        if(shop.getPassword() == null)
            shop.setPassword(resetPassword);
        if(shop.getFansCount() == null)
            shop.setFansCount(0);
        shopMapper.insert(shop);
    }

    @Override
    public void updateById(Shop shop) {
        shopMapper.updateById(shop);
    }

    @Override
    public void removeById(List<Integer> ids) {
        shopMapper.removeByIds(ids);
    }

    /**
     * 判断是否已经存在
     * @param shop
     */
    private void check(Shop shop){
        Shop legacy = shopMapper.selectById(shop.getId());
        if(legacy != null && legacy.getId().equals(shop.getId())){
            throw new CustomException("Shop already exists!");
        }
    }

    /**
     * 判断是否重名
     * @param shop
     */
    private void checkName(Shop shop){
        Shop legacy = shopMapper.selectByUsername(shop.getUsername());
        if(legacy != null && legacy.getId().intValue() != shop.getId().intValue()){
            throw new CustomException("Username already exist!");
        }
    }

}
