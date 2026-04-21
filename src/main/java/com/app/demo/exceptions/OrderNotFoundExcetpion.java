package com.app.demo.exceptions;


public class OrderNotFoundExcetpion extends RuntimeException {
    private String message;

    public OrderNotFoundExcetpion() {

    }

    public OrderNotFoundExcetpion(String msg) {
        super(msg);
        this.message = msg;
    }
    
}
