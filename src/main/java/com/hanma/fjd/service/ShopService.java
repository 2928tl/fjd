package com.hanma.fjd.service;

import com.hanma.fjd.pojo.Shop;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;

public interface ShopService {
    Shop save(Shop shop);
    Shop findOne(Integer id);
    Page<Shop> findAll(Pageable pageable);
    Page<Shop> findAllByState(Pageable pageable, Integer state);
}
