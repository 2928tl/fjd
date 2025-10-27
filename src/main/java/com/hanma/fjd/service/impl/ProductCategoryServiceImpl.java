package com.hanma.fjd.service.impl;

import com.hanma.fjd.pojo.ProductCategory;
import com.hanma.fjd.repository.ProductCategoryRepository;
import com.hanma.fjd.service.ProductCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductCategoryServiceImpl implements ProductCategoryService {
    @Autowired
    private ProductCategoryRepository repository;
    @Override
    public ProductCategory save(ProductCategory category){
        return repository.save(category);
    }
    @Override
    public ProductCategory findOne(Integer id){
        return repository.getReferenceById(id);
    }
    @Override
    public List<ProductCategory> findByStatus(Integer shopId, Integer status){
        return repository.findByShopIdAndStatus(shopId,status);
    }
}
