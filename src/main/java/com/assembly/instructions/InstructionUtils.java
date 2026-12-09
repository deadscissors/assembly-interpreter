package com.assembly.instructions;

import com.assembly.core.ProgramState;
import com.assembly.exceptions.InvalidMemoryAddressException;
import com.assembly.exceptions.InvalidRegisterNameException;

/**
 * Small helper methods shared by all the instruction classes.
 *
 * Operand formats this class understands:
 *   - Register:        "R0" .. "R7"  (case-insensitive)
 *   - Memory address:  "M50" or just "50"
 *   - Number:          "10", "-3"
 */
public class InstructionUtils {

    private InstructionUtils() {
        // only static helpers, no objects needed
    }

    /** Turns "R3" into 3. Throws InvalidRegisterNameException if it is not R0-R7. */
    public static int registerIndex(String operand) {
        String op = operand.trim().toUpperCase();
        if (!op.matches("R[0-7]")) {
            throw new InvalidRegisterNameException(operand);
        }
        return op.charAt(1) - '0';
    }

    /** Returns the value stored in a register, e.g. readRegister(state, "R1"). */
    public static int readRegister(ProgramState state, String operand) {
        return state.getRegisters()[registerIndex(operand)];
    }

    /** Stores a value in a register, e.g. writeRegister(state, "R1", 10). */
    public static void writeRegister(ProgramState state, String operand, int value) {
        state.setRegister(registerIndex(operand), value);
    }

    /**
     * Reads a "source" operand. It can be a register (R0-R7) or a plain number.
     * Example: value(state, "R2") returns what is in R2, value(state, "5") returns 5.
     */
    public static int value(ProgramState state, String operand) {
        String op = operand.trim();
        if (isNumber(op)) {
            return Integer.parseInt(op);
        }
        // not a number, so it must be a register (throws if the name is invalid)
        return readRegister(state, op);
    }

    /** Turns "M50" or "50" into 50 and checks it is between 0 and 255. */
    public static int memoryAddress(ProgramState state, String operand) {
        String op = operand.trim().toUpperCase();
        if (op.startsWith("M")) {
            op = op.substring(1);
        }
        if (!isNumber(op)) {
            throw new IllegalArgumentException("Invalid memory address: " + operand);
        }
        int address = Integer.parseInt(op);
        if (address < 0 || address >= state.getMemorySize()) {
            throw new InvalidMemoryAddressException(address);
        }
        return address;
    }

    /**
     * Updates the flags after an arithmetic result.
     * Both flags are cleared first, then Z = (result is 0), N = (result is negative).
     */
    public static void updateFlags(ProgramState state, int result) {
        state.setZeroFlag(false);
        state.setNegativeFlag(false);

        state.setZeroFlag(result == 0);
        state.setNegativeFlag(result < 0);
    }

    /** Text like "Z=0, N=1" for the trace output. */
    public static String flagsText(ProgramState state) {
        return "Z=" + (state.isZeroFlag() ? 1 : 0) + ", N=" + (state.isNegativeFlag() ? 1 : 0);
    }

    /** True if the text is a whole number such as "12" or "-4". */
    public static boolean isNumber(String text) {
        return text.matches("-?\\d+");
    }
}
