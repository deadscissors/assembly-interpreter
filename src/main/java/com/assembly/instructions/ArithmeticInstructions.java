package com.assembly.instructions;

import static com.assembly.instructions.InstructionUtils.flagsText;
import static com.assembly.instructions.InstructionUtils.updateFlags;
import static com.assembly.instructions.InstructionUtils.value;
import static com.assembly.instructions.InstructionUtils.writeRegister;

import com.assembly.core.ProgramState;
import com.assembly.exceptions.DivisionByZeroException;

/**
 * MOV, ADD, SUB, MUL, DIV
 *
 * Every method returns a short text describing what happened,
 * e.g. "R0 = 1 (Z=0, N=0)", so the Interpreter can print the trace line.
 */
public class ArithmeticInstructions {

    /** MOV Rx, value  ->  Rx = value */
    public static String MOV(ProgramState state, String rx, String number) {
        int result = value(state, number);
        writeRegister(state, rx, result);
        return rx + " = " + result;
    }

    /** ADD Rx, Ry, Rz  ->  Rx = Ry + Rz  (sets Z and N) */
    public static String ADD(ProgramState state, String rx, String ry, String rz) {
        int result = value(state, ry) + value(state, rz);
        return save(state, rx, result);
    }

    /** SUB Rx, Ry, Rz  ->  Rx = Ry - Rz  (sets Z and N) */
    public static String SUB(ProgramState state, String rx, String ry, String rz) {
        int result = value(state, ry) - value(state, rz);
        return save(state, rx, result);
    }

    /** MUL Rx, Ry, Rz  ->  Rx = Ry * Rz  (sets Z and N) */
    public static String MUL(ProgramState state, String rx, String ry, String rz) {
        int result = value(state, ry) * value(state, rz);
        return save(state, rx, result);
    }

    /** DIV Rx, Ry, Rz  ->  Rx = Ry / Rz  (integer division, sets Z and N, stops on divide by 0) */
    public static String DIV(ProgramState state, String rx, String ry, String rz) {
        int divisor = value(state, rz);
        if (divisor == 0) {
            state.setRunning(false);
            throw new DivisionByZeroException();
        }
        int result = value(state, ry) / divisor;
        return save(state, rx, result);
    }

    /** Stores the result, updates the flags and builds the trace text. */
    private static String save(ProgramState state, String rx, int result) {
        writeRegister(state, rx, result);
        updateFlags(state, result);
        return rx + " = " + result + " (" + flagsText(state) + ")";
    }
}
