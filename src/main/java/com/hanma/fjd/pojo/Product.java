package com.hanma.fjd.pojo;

import com.hanma.fjd.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "hanma_product")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private Integer sales;
    private BigDecimal price;
    private BigDecimal oldPrice;
    private Integer productStock;
    private String imgUrl;
    private String type;
    private Integer status= StatusEnum.STATUS_YES.getCode();
}
