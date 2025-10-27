package com.hanma.fjd.service.impl;

import com.hanma.fjd.pojo.Shop;
import com.hanma.fjd.repository.ShopRepository;
import com.hanma.fjd.service.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ShopServiceImpl implements ShopService {
    @Autowired
    private ShopRepository repository;
    @Override
    public Shop save(Shop shop){
        return repository.save(shop);
    }
    @Override
    public Shop findOne(Integer id){
        return repository.getById(id);
    }
    @Override
    public Page<Shop> findAll(Pageable pageable){
        return repository.findAll(pageable);
    }
    @Override
    public Page<Shop> findAllByState(Pageable pageable, Integer state){
        return repository.findAllByStateOrderByIdDesc(pageable, state);
    }
}
