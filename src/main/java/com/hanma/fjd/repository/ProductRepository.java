package com.hanma.fjd.repository;

import com.hanma.fjd.pojo.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
    List<Product> findByShopIdAndTypeInOrderByIdDesc(Integer shopId, List<String> types);
}
