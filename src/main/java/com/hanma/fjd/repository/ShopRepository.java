package com.hanma.fjd.repository;

import com.hanma.fjd.pojo.Shop;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShopRepository extends JpaRepository<Shop, Integer> {
    //分页查询热门店铺根据ID倒序
    Page<Shop> findAllByStateOrderByIdDesc(Pageable pageable, Integer state);
}
