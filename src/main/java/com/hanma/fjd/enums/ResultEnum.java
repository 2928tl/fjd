package com.hanma.fjd.enums;

public enum ResultEnum {
    SHOPCATEGORY_NOT_EXIST(10,"店铺分类不存在"),
    SHOP_NOT_EXIST(11,"店铺不存在"),
    PRODUCT_NOT_EXIST(20,"商品不存在"),
    USER_PARAMS_ERROR(31,"用户参数错误"),
    USER_PASSWORD_DISCORDANT(32,"用户密码不一致"),
    USER_EXISIT_YES(33,"用户已存在"),
    USER_REGISTER_ERROR(34,"用户注册失败"),
    USER_REQUEST_ERROR(35,"用户请求失败"),
    USER_PASSWORD_EROR(36,"用户密码错误"),
    USER_EXISIT_NO(37,"用户不存在");
    Integer code;
    String message;
    ResultEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
    public Integer getCode() {
        return code;
    }
    public String getMessage() {
        return message;
    }
    public void setCode(Integer code) {
        this.code = code;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}
