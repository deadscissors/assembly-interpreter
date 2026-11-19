package com.assembly.exceptions;

public class InvalidMemoryAddressException extends RuntimeException {

    public InvalidMemoryAddressException(int address) {
        super("Invalid memory address: " + address
                + ". Valid addresses are between 0 and 255.");
    }

}