package com.devinsight.common.exception;

public class NotFoundException extends ServiceException {
    public NotFoundException(String message){
        super(message, 404);
    }
}
