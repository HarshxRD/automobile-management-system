package com.automobile.custom.exceptions;

@SuppressWarnings("serial")
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String errMesg) {
        super(errMesg);
    }

}