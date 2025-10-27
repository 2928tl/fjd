package com.hanma.fjd.service;

import com.hanma.fjd.pojo.ShopCategory;

import java.util.List;

public interface ShopCategoryService {
    ShopCategory save(ShopCategory shopCategory);
    ShopCategory findOne(Integer categoryid);
    List<ShopCategory> findAll();
    List<ShopCategory> findAllByStatus(Integer status);
}
