package com.workflowhub.project.exception;

public class InvalidDateException extends RuntimeException{
    public InvalidDateException() {
        super("Start date should be less than end date");
    }
}
