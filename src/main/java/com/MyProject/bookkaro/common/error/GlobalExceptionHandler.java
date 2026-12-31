package com.MyProject.bookkaro.common.error;


import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@Order(1)
@RestControllerAdvice
public class GlobalExceptionHandler {


    //method for handling exceptions can be added here, for example:
     @ExceptionHandler(MethodArgumentNotValidException.class)
     public ResponseEntity<ApiError> handleValidationException(MethodArgumentNotValidException ex) {
         Map<String, String> errors = ex.getBindingResult().getFieldErrors().stream()
                 .collect(java.util.stream.Collectors.toMap(
                         fieldError -> fieldError.getField(),
                         fieldError -> fieldError.getDefaultMessage()
                 ));
         ApiError apiError = ApiError.create(Instant.now(), HttpStatus.BAD_REQUEST.value(), "Validation failed", errors);
         return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);

     }


}
