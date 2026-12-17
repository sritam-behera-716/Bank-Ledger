package com.bankledger.common.exception;

public class ResourceUpdateFailedException extends RuntimeException {
    public ResourceUpdateFailedException(String message) {
        super(message);
    }
}
