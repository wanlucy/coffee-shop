package com.wbu.coffee;

public class BusinessException extends RuntimeException{
    public BusinessException(String msg){
        super(msg);
    }
}
