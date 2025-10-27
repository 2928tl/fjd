package com.hanma.fjd.service.impl;

import com.hanma.fjd.pojo.ShopCategory;
import com.hanma.fjd.repository.ShopCategoryRepository;
import com.hanma.fjd.service.ShopCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopCategoryServiceImpl implements ShopCategoryService {
    @Autowired
    private ShopCategoryRepository repository;
    @Override
    public ShopCategory save(ShopCategory shopCategory) {
        return repository.save(shopCategory);
    }
    @Override
    public ShopCategory findOne(Integer categoryId){
        return repository.getReferenceById(categoryId);
    }
    @Override
    public List<ShopCategory> findAll(){
        return repository.findAll();
    }
    @Override
    public List<ShopCategory> findAllByStatus(Integer status){
        return repository.findByStatus(status);
    }
}
