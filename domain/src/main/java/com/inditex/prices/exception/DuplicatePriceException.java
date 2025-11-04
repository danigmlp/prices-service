package com.inditex.prices.exception;

public class DuplicatePriceException extends RuntimeException {
    public DuplicatePriceException(Integer priority) {
        super("Found multiple prices with the same priority: " + priority);
    }
}