package com.hanma.fjd.pojo;

import com.hanma.fjd.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.Data;

@Entity       //声明这是一个 JPA 实体类，会被 ORM 框架（如 Hibernate）管理，对应数据库中的一张表
@Table(name = "hanma_shop_category")     //指定该实体类映射的数据库表名（若不指定，默认使用类名作为表名）
@Data
public class ShopCategory {
//    类目ID
    @Id    //声明该字段为实体类的主键
    //主键生成策略就是通常所说 的主键自增长
    @GeneratedValue(strategy = GenerationType.IDENTITY)     //指定主键生成策略为 "自增长"（对应数据库中的 AUTO_INCREMENT），
                                                            // 插入数据时无需手动设置主键值，由数据库自动生成。
    private Integer id;
    //店铺名字
    private String name;
    //店铺图片
    private String img_url;
    //店铺状态
    private Integer status= StatusEnum.STATUS_YES.getCode();
}
