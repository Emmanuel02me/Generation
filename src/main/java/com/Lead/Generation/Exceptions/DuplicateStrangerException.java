package com.Lead.Generation.Exceptions;

public class DuplicateStrangerException extends RuntimeException {
    public DuplicateStrangerException(String email) {
        super("The Lead with the email : " + email + " already exists !!");
    }
}
