package com.example.demo.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(TaskAlreadyExist.class)
    public String handleTaskAlreadyExist(TaskAlreadyExist e) {
        return e.getMessage();
    }
    @ExceptionHandler(TaskNotFounded.class)
    public String handleTaskNotFounded(TaskNotFounded e) {
        return e.getMessage();
    }
}
