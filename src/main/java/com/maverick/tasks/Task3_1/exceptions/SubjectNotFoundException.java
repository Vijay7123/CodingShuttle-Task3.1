package com.maverick.tasks.Task3_1.exceptions;

public class SubjectNotFoundException extends RuntimeException{
    
    public SubjectNotFoundException(Long id) {
        super("Could not find subject " + id);
    }
}
