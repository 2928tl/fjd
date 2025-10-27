package com.hanma.fjd.repository;

import com.hanma.fjd.pojo.ShopCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShopCategoryRepository extends JpaRepository<ShopCategory, Integer> {
    // 通过状态查询店铺类别, 返回一个店铺类别列表
    List<ShopCategory> findByStatus(Integer status);
}
