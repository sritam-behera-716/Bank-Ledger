package com.bankledger.exception;

public class ResourceUpdateFailedException extends RuntimeException {
    public ResourceUpdateFailedException(String message) {
        super(message);
    }
}
