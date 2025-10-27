package com.hanma.fjd.BO;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductBo {
    private Integer id;
    private String name;
    private Integer sales;
    private BigDecimal price;
    private BigDecimal oldPrice;
    @JsonProperty("img_url")
    private String imgUrl;
}
