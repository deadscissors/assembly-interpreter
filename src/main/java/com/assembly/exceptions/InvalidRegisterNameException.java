package com.assembly.exceptions;

public class InvalidRegisterNameException extends RuntimeException {

    public InvalidRegisterNameException(String register) {
        super("Invalid register: " + register
                + ". Valid registers are R0 through R7.");
    }

}