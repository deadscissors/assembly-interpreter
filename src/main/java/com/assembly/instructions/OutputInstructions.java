package com.assembly.instructions;

import static com.assembly.instructions.InstructionUtils.readRegister;

import com.assembly.core.ProgramState;

/**
 * PRINT, HALT
 */
public class OutputInstructions {

    /** PRINT Rx  ->  prints the value of Rx to the console */
    public static String PRINT(ProgramState state, String rx) {
        int value = readRegister(state, rx);
        System.out.println(value);
        return "Output: " + value;
    }

    /** HALT  ->  stops the program */
    public static String HALT(ProgramState state) {
        state.setRunning(false);
        return "Program halted";
    }
}
