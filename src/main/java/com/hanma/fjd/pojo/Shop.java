package com.hanma.fjd.pojo;

import com.hanma.fjd.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "hanma_shop")
@Data
public class Shop {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
    private Integer cateId;
    private String name;
    private Integer sales;
    private Integer expressLimit;
    private BigDecimal expressPrice;
    private String desc;
    private String imgUrl;
    private Integer state;
    private Integer status = StatusEnum.STATUS_YES.getCode();
}
