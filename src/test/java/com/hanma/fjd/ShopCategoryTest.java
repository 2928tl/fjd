package com.hanma.fjd;

import com.hanma.fjd.pojo.ShopCategory;
import com.hanma.fjd.repository.ShopCategoryRepository;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@SpringBootTest
@RunWith(SpringRunner .class)
@Slf4j
public class ShopCategoryTest {
    @Autowired
    private ShopCategoryRepository repository;
    //查询一条记录
    @Test
    public void findOneTest(){
        ShopCategory result= repository.getById(1);
        log.info("result={}",result);
    }
    //增加记录
    @Test
    public void addTest(){
        ShopCategory shopCategory= new ShopCategory();
        shopCategory.setName("签到");
        shopCategory.setImg_url("http://webapi.hanmaweilai.com/public/static/imges/签到.png");
        repository.save(shopCategory);
    }
    //修改记录
    @Test
    public void saveTest(){
        ShopCategory shopCategory= new ShopCategory();
        shopCategory.setName("超市");
        shopCategory.setImg_url("http://webapi.hanmaweilai.com/public/static/imges/超市.png");
        repository.save(shopCategory);
    }
    //查询记录
    @Test
    public void selectTest(){
        List<ShopCategory> result = repository.findAll();
        log.info("result={}",result);
    }
    //根据status状态查询记录
    @Test
    public void findByStatusTest(){
        List<ShopCategory> result = repository.findByStatus(1);
        log.info("result={}",result);
    }

}

