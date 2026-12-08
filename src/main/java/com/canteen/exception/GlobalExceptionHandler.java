package com.canteen.exception;

import com.canteen.entity.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<String> handleProductNotFoundException(ProductNotFoundException e) {
        System.out.println("GLOBAL EXCEPTION HANDLER EXECUTED");

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }

}
