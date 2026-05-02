package com.airtribe.learntrack.exception;
import java.lang.Exception;

// Custom exception for entity not found scenarios
public class EntityNotFoundException extends Exception {
    public EntityNotFoundException(String message) {
        //calling superclass constructor to set the exception message
        super(message);
    }
}
