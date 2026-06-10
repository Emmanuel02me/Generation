package com.Lead.Generation.Exceptions;

public class StrangerNotFoundException extends RuntimeException {
    public StrangerNotFoundException(Long id) {
        super("The Lead with ID : " + id + " was not found !!");
    }
}
