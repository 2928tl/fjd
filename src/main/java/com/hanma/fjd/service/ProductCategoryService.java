package com.hanma.fjd.service;

import com.hanma.fjd.pojo.ProductCategory;

import java.util.List;

public interface ProductCategoryService {
    ProductCategory save(ProductCategory category);
    ProductCategory findOne(Integer id);
    List<ProductCategory> findByStatus(Integer shopId, Integer status);
}
