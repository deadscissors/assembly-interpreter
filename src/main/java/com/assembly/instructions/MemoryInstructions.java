package com.assembly.instructions;

import static com.assembly.instructions.InstructionUtils.memoryAddress;
import static com.assembly.instructions.InstructionUtils.readRegister;
import static com.assembly.instructions.InstructionUtils.writeRegister;

import com.assembly.core.ProgramState;

/**
 * LOAD, STORE
 *
 * The address can be given as "M50" (how the Parser stores it) or just "50".
 * Addresses outside 0-255 throw InvalidMemoryAddressException.
 */
public class MemoryInstructions {

    /** LOAD Rx, address  ->  Rx = Memory[address] */
    public static String LOAD(ProgramState state, String rx, String address) {
        int index = memoryAddress(state, address);
        int value = state.getMemory()[index];
        writeRegister(state, rx, value);
        return rx + " = Memory[" + index + "] = " + value;
    }

    /** STORE Rx, address  ->  Memory[address] = Rx */
    public static String STORE(ProgramState state, String rx, String address) {
        int index = memoryAddress(state, address);
        int value = readRegister(state, rx);
        state.setMemory(index, value);
        return "Memory[" + index + "] = " + value;
    }
}
