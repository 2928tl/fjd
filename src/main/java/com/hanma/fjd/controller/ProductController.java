package com.hanma.fjd.controller;

import com.hanma.fjd.BO.ProductCategoryBo;
import com.hanma.fjd.domain.Result;
import com.hanma.fjd.enums.ResultEnum;
import com.hanma.fjd.enums.StatusEnum;
import com.hanma.fjd.exception.SellException;
import com.hanma.fjd.pojo.ProductCategory;
import com.hanma.fjd.pojo.Shop;
import com.hanma.fjd.service.ProductCategoryService;
import com.hanma.fjd.service.ProductService;
import com.hanma.fjd.service.ShopService;
import com.hanma.fjd.utils.ResultUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductController {
    @Autowired
    private ProductCategoryService categoryService;
    @GetMapping("/product/categorys/{shop_id}")
    public Result<ProductCategory> getCategorys(@PathVariable ("shop_id") Integer shopId){
        List<ProductCategory> categoryList = categoryService.findByStatus(shopId, StatusEnum.STATUS_YES.getCode());
        if (categoryList.isEmpty()){
            throw new SellException(ResultEnum.PRODUCT_NOT_EXIST);
        }
        return ResultUtil.success(categoryList);
    }
    @Autowired
    private ShopService shopService;
    @Autowired
    private ProductService productService;
    @GetMapping("/product/{shop_id}")
    public Result<List<ProductCategoryBo>> getProductsByShopId(@PathVariable("shop_id") Integer shopId){
        Shop shop = shopService.findOne(shopId);
        if(shop == null){
            throw new SellException(ResultEnum.SHOP_NOT_EXIST);
        }
        List<ProductCategoryBo> productCategoryBos = productService.findByShopId(shopId);
        if(productCategoryBos.isEmpty()){
            throw new SellException(ResultEnum.PRODUCT_NOT_EXIST);
        }
        return ResultUtil.success(productCategoryBos);
    }
}
