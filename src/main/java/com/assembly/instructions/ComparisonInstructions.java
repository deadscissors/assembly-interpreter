package com.assembly.instructions;

import static com.assembly.instructions.InstructionUtils.flagsText;
import static com.assembly.instructions.InstructionUtils.readRegister;
import static com.assembly.instructions.InstructionUtils.value;

import com.assembly.core.ProgramState;

/**
 * CMP
 */
public class ComparisonInstructions {

    /**
     * CMP Rx, Ry
     * Clears both flags, then:
     *   Z = 1 if Rx == Ry
     *   N = 1 if Rx <  Ry
     */
    public static String CMP(ProgramState state, String rx, String ry) {
        int first = readRegister(state, rx);
        int second = value(state, ry);

        state.setZeroFlag(false);
        state.setNegativeFlag(false);

        state.setZeroFlag(first == second);
        state.setNegativeFlag(first < second);

        return flagsText(state);
    }
}
