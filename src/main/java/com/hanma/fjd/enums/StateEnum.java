package com.hanma.fjd.enums;

public enum StateEnum {
    STATE_NO(0,"正常"),
    STATE_YES(1,"推荐");
    Integer code;
    String message;
    StateEnum(Integer code, String message) {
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
