package com.hanma.fjd.controller;

import com.hanma.fjd.domain.Result;
import com.hanma.fjd.enums.ResultEnum;
import com.hanma.fjd.enums.StateEnum;
import com.hanma.fjd.enums.StatusEnum;
import com.hanma.fjd.exception.SellException;
import com.hanma.fjd.pojo.Shop;
import com.hanma.fjd.pojo.ShopCategory;
import com.hanma.fjd.service.ShopCategoryService;
import com.hanma.fjd.service.ShopService;
import com.hanma.fjd.utils.ResultUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ShopController {
    @Autowired
    private ShopCategoryService categoryService;
    @GetMapping("/categorys")
    public Result<ShopCategory> getCategorys(){
        List<ShopCategory> categoryList = categoryService.findAllByStatus(StatusEnum.STATUS_YES.getCode());
        if (categoryList.isEmpty()){
            throw new SellException(ResultEnum.SHOPCATEGORY_NOT_EXIST);
        }
        return ResultUtil.success(categoryList);
    }
    @Autowired
    private ShopService shopService;
    //获取热门店铺
    @GetMapping("/hotShops")
    public Result<List<Shop>> getHotShops(@RequestParam(name = "start", defaultValue = "1") Integer start,
                                          @RequestParam(name = "page" , defaultValue = "10") Integer page){
        //这里需要注意查询的数据的第一页，start是从开始的
        start =start <=1? 0:start-1;
        Pageable pageable = PageRequest.of(start,page);
        Page<Shop> shopPage = shopService.findAllByState(pageable, StateEnum.STATE_YES.getCode());
        if (shopPage.getContent().isEmpty()){
            throw new SellException(ResultEnum.SHOP_NOT_EXIST);
        }
        return ResultUtil.success(shopPage.getContent());
    }
    @GetMapping("/shop/{id}")
    public  Result<Shop> getShop(@PathVariable("id") Integer id){
        Shop shop = shopService.findOne(id);
        if (shop == null){
            throw new SellException(ResultEnum.SHOP_NOT_EXIST);
        }
        return ResultUtil.success(shop);
    }
}
