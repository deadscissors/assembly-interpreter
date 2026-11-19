package com.assembly.exceptions;

public class UnknownOpcodeException extends RuntimeException {

    public UnknownOpcodeException(String opcode) {
        super("Unknown opcode: " + opcode
                + ". Instruction is not supported.");
    }

}