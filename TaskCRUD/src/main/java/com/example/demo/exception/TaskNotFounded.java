package com.example.demo.exception;

public class TaskNotFounded extends RuntimeException {
    public TaskNotFounded(String message) {
        super(message);
    }
}
