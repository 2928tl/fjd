package com.hanma.fjd.service;

import com.hanma.fjd.BO.ProductCategoryBo;
import com.hanma.fjd.pojo.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    Product save(Product product);
    Product findOne(Integer id);
    Page<Product> findAll(Pageable pageable);
    List<ProductCategoryBo> findByShopId(Integer shopId);
}
