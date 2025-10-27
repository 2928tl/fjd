package com.hanma.fjd.service.impl;

import com.hanma.fjd.BO.ProductBo;
import com.hanma.fjd.BO.ProductCategoryBo;
import com.hanma.fjd.enums.ResultEnum;
import com.hanma.fjd.enums.StatusEnum;
import com.hanma.fjd.exception.SellException;
import com.hanma.fjd.pojo.Product;
import com.hanma.fjd.pojo.ProductCategory;
import com.hanma.fjd.repository.ProductRepository;
import com.hanma.fjd.service.ProductCategoryService;
import com.hanma.fjd.service.ProductService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository repository;
    @Override
    public Product save(Product product){
        return repository.save(product);
    }
    @Override
    public Product findOne(Integer id){
        return repository.getReferenceById(id);
    }
    @Override
    public Page<Product> findAll(Pageable pageable){
        return repository.findAll(pageable);
    }
    @Autowired
    private ProductCategoryService categoryService;
    //根据店铺id中的商品分类获取商品
    @Override
    public List<ProductCategoryBo> findByShopId(Integer shopId){
        //根据店铺获取所有分类
        List<ProductCategory> categorys = categoryService.findByStatus(shopId, StatusEnum.STATUS_YES.getCode());
        if (categorys.isEmpty()){
            throw new SellException((ResultEnum.PRODUCT_NOT_EXIST));
        }
        List<String> categoryTypes = categorys.stream().map(e->e.getType()).collect(Collectors.toList());
        List<Product> products = repository.findByShopIdAndTypeInOrderByIdDesc(shopId, categoryTypes);
        //开始组装数据
        List<ProductCategoryBo> categoryBos = new ArrayList<>();
        for(ProductCategory category:categorys){
            ProductCategoryBo categoryBo = new ProductCategoryBo();
            List<ProductBo> productBos = new ArrayList<>();
            for(Product product:products){
                if(category.getType().equals(product.getType())&& product.getStatus().equals(StatusEnum.STATUS_YES.getCode())){
                    ProductBo productBo = new ProductBo();
                    //复制属性到指定目标
                    BeanUtils.copyProperties(product,productBo);
                    productBos.add(productBo);
                }
            }
            BeanUtils.copyProperties(category,categoryBo);
            categoryBo.setProductBoList(productBos);
            categoryBos.add(categoryBo);
        }
        return categoryBos;
    }
}
