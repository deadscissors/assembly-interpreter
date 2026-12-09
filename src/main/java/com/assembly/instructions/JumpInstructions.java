package com.assembly.instructions;

import java.util.Map;

import com.assembly.core.ProgramState;

/**
 * JMP, JZ, JN, JNZ
 *
 * A jump works by changing the program counter to the instruction index
 * saved for that label in state.getLabels().
 */
public class JumpInstructions {

    /** JMP label  ->  always jump */
    public static String JMP(ProgramState state, String label) {
        return jumpIf(state, true, label);
    }

    /** JZ label  ->  jump if the Zero flag is set */
    public static String JZ(ProgramState state, String label) {
        return jumpIf(state, state.isZeroFlag(), label);
    }

    /** JN label  ->  jump if the Negative flag is set */
    public static String JN(ProgramState state, String label) {
        return jumpIf(state, state.isNegativeFlag(), label);
    }

    /** JNZ label  ->  jump if the Zero flag is NOT set */
    public static String JNZ(ProgramState state, String label) {
        return jumpIf(state, !state.isZeroFlag(), label);
    }

    /** Jumps to the label only when the condition is true. */
    private static String jumpIf(ProgramState state, boolean condition, String label) {
        int target = findLabel(state, label); // checks the label exists even if we don't jump
        if (condition) {
            state.setProgramCounter(target);
            return "Jump taken -> Line " + target;
        }
        return "Jump not taken";
    }

    /** Looks up the label (ignoring upper/lower case). Throws if it does not exist. */
    private static int findLabel(ProgramState state, String label) {
        String name = label.trim();
        Map<String, Integer> labels = state.getLabels();

        if (labels.containsKey(name)) {
            return labels.get(name);
        }
        for (Map.Entry<String, Integer> entry : labels.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(name)) {
                return entry.getValue();
            }
        }
        state.setRunning(false);
        throw new IllegalArgumentException("Unknown label: " + label);
    }
}
