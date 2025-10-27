package com.hanma.fjd.pojo;

import com.hanma.fjd.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hanma_product_category")
@Data
public class ProductCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer shopId;
    private String name;
    private String type;
    private Integer status= StatusEnum.STATUS_YES.getCode();
}
