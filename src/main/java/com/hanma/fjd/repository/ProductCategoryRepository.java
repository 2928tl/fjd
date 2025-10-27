package com.hanma.fjd.repository;

import com.hanma.fjd.pojo.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductCategoryRepository extends JpaRepository<ProductCategory,Integer> {
    //通过id和状态查询
    List<ProductCategory> findByShopIdAndStatus(Integer shopId,Integer status);
}
