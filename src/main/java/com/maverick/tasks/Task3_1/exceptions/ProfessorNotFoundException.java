package com.maverick.tasks.Task3_1.exceptions;

public class ProfessorNotFoundException extends RuntimeException{

    public ProfessorNotFoundException(Long id) {
        super("Could not find professor " + id);
    }
}
