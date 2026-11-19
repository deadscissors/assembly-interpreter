package com.assembly.exceptions;

public class MissingHaltException extends RuntimeException {

    public MissingHaltException() {
        super("Missing HALT: program reached the end without encountering a HALT instruction.");
    }

    public MissingHaltException(String message) {
        super(message);
    }
}