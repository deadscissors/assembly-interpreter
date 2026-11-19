package com.assembly.exceptions;

public class DivisionByZeroException extends RuntimeException {

    public DivisionByZeroException() {
        super("Division by zero: cannot divide by 0.");
    }

}