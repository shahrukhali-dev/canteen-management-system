package com.canteen.exception;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException( String message) {
        super(message);
    }


}
