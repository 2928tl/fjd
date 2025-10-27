package com.hanma.fjd.pojo;

import com.hanma.fjd.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

//用户实体类,对应数据库中的 hanma_user 表
@Entity
@Table(name = "hanma_user")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String username;
    private String password;
    private String numbers;
    private String nickname;
    private String mobile;
    private BigDecimal money;
    private Integer coupons;
    private BigDecimal gold;
    private BigDecimal iou;
    private Integer status = StatusEnum.STATUS_YES.getCode();
}
