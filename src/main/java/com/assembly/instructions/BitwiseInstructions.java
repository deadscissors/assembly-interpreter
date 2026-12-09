package com.assembly.instructions;

import static com.assembly.instructions.InstructionUtils.value;
import static com.assembly.instructions.InstructionUtils.writeRegister;

import com.assembly.core.ProgramState;

/**
 * AND, OR, XOR, NOT, SHL, SHR
 *
 * Every method returns a short text describing what happened, e.g. "R6 = 8".
 */
public class BitwiseInstructions {

    /** AND Rx, Ry, Rz  ->  Rx = Ry & Rz */
    public static String AND(ProgramState state, String rx, String ry, String rz) {
        int result = value(state, ry) & value(state, rz);
        return save(state, rx, result);
    }

    /** OR Rx, Ry, Rz  ->  Rx = Ry | Rz */
    public static String OR(ProgramState state, String rx, String ry, String rz) {
        int result = value(state, ry) | value(state, rz);
        return save(state, rx, result);
    }

    /** XOR Rx, Ry, Rz  ->  Rx = Ry ^ Rz */
    public static String XOR(ProgramState state, String rx, String ry, String rz) {
        int result = value(state, ry) ^ value(state, rz);
        return save(state, rx, result);
    }

    /** NOT Rx, Ry  ->  Rx = ~Ry  (flips every bit) */
    public static String NOT(ProgramState state, String rx, String ry) {
        int result = ~value(state, ry);
        return save(state, rx, result);
    }

    /** SHL Rx, Ry, n  ->  Rx = Ry << n  (shift left by n bits) */
    public static String SHL(ProgramState state, String rx, String ry, String n) {
        int result = value(state, ry) << value(state, n);
        return save(state, rx, result);
    }

    /** SHR Rx, Ry, n  ->  Rx = Ry >> n  (shift right by n bits) */
    public static String SHR(ProgramState state, String rx, String ry, String n) {
        int result = value(state, ry) >> value(state, n);
        return save(state, rx, result);
    }

    /** Stores the result and builds the trace text. */
    private static String save(ProgramState state, String rx, int result) {
        writeRegister(state, rx, result);
        return rx + " = " + result;
    }
}
