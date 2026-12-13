package com.assembly.core;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.assembly.exceptions.MissingHaltException;
import com.assembly.exceptions.UnknownOpcodeException;
import com.assembly.instructions.ArithmeticInstructions;
import com.assembly.instructions.BitwiseInstructions;
import com.assembly.instructions.ComparisonInstructions;
import com.assembly.instructions.JumpInstructions;
import com.assembly.instructions.MemoryInstructions;
import com.assembly.instructions.OutputInstructions;

public class Interpreter {

    File file;

    Map<String, Integer> paramCount = new HashMap<>();
    
    public Interpreter(File file) {
        this.file=file;
    }

    public Interpreter() {}

    private void initializeParamCount() {
        paramCount.put("MOV", 2);
        paramCount.put("ADD", 3);
        paramCount.put("SUB", 3);
        paramCount.put("MUL", 3);
        paramCount.put("DIV", 3);
        paramCount.put("AND", 3);
        paramCount.put("OR", 3);
        paramCount.put("XOR", 3);
        paramCount.put("NOT", 2);
        paramCount.put("SHL", 3);
        paramCount.put("SHR", 3);
        paramCount.put("LOAD", 2);
        paramCount.put("STORE", 2);
        paramCount.put("CMP", 2);
        paramCount.put("JMP", 1);
        paramCount.put("JZ", 1);
        paramCount.put("JN", 1);
        paramCount.put("JNZ", 1);
        paramCount.put("PRINT", 1);
        paramCount.put("HALT", 0);
    }
    

// private void parseExample(ProgramState state) {
//     List<List<String>> instructions = new ArrayList<>();

//     // Initialize registers
//     instructions.add(Arrays.asList("MOV", "R0", "0"));
//     instructions.add(Arrays.asList("MOV", "R1", "1"));
//     instructions.add(Arrays.asList("MOV", "R2", "5"));

//     // Calculate sum from 1 to 5
//     instructions.add(Arrays.asList("ADD", "R0", "R0", "R1"));
//     instructions.add(Arrays.asList("ADD", "R1", "R1", "1"));
//     instructions.add(Arrays.asList("CMP", "R1", "R2"));
//     instructions.add(Arrays.asList("JNZ", "loop"));

//     // Add the final value
//     instructions.add(Arrays.asList("ADD", "R0", "R0", "R2"));
//     instructions.add(Arrays.asList("PRINT", "R0"));

//     // Store result in memory and reload it
//     instructions.add(Arrays.asList("STORE", "R0", "10"));
//     instructions.add(Arrays.asList("MOV", "R3", "0"));
//     instructions.add(Arrays.asList("LOAD", "R3", "10"));
//     instructions.add(Arrays.asList("PRINT", "R3"));

//     // Test bitwise operations
//     instructions.add(Arrays.asList("MOV", "R4", "12"));
//     instructions.add(Arrays.asList("MOV", "R5", "10"));

//     instructions.add(Arrays.asList("AND", "R6", "R4", "R5"));
//     instructions.add(Arrays.asList("PRINT", "R6"));

//     instructions.add(Arrays.asList("OR", "R6", "R4", "R5"));
//     instructions.add(Arrays.asList("PRINT", "R6"));

//     instructions.add(Arrays.asList("XOR", "R6", "R4", "R5"));
//     instructions.add(Arrays.asList("PRINT", "R6"));

//     instructions.add(Arrays.asList("SHL", "R6", "R4", "2"));
//     instructions.add(Arrays.asList("PRINT", "R6"));

//     instructions.add(Arrays.asList("SHR", "R6", "R4", "1"));
//     instructions.add(Arrays.asList("PRINT", "R6"));

//     instructions.add(Arrays.asList("HALT"));

//     state.setInstructions(instructions);
//     state.getLabels().put("loop",3);

// }

    public void run() {
        ProgramState state = new ProgramState(); 
        initializeParamCount();
        
       try {
    Parser.checkPath(file);
    Parser.parse(file, state);
} catch (RuntimeException e) {
    System.err.println("Error: " + e.getMessage());
    return;
}
        //Run program
        while (state.isRunning()) {
            
            // fetch instruction using PC
            int PC = state.getProgramCounter();
            List<List<String>> instructions = state.getInstructions();

            if (PC>=instructions.size()) {
                System.err.println(new MissingHaltException());
                state.setRunning(false);
                break;

            }

            List<String> instruction = instructions.get(PC);

            // update PC
            state.setProgramCounter(++PC);
            
            // decode and excute instruction
            String name = instruction.get(0).toUpperCase();

if (!paramCount.containsKey(name)) {
    throw new UnknownOpcodeException(name);
}

if (instruction.size() - 1 != paramCount.get(name)) {
    throw new UnknownOpcodeException(instruction.toString());
}
            try {
                String result = switch (name) {
                    

                    // ArithmeticInstructions
                    case "MOV" -> ArithmeticInstructions.MOV(
                        state, instruction.get(1), instruction.get(2));
                    case "ADD" -> ArithmeticInstructions.ADD(
                        state, instruction.get(1), instruction.get(2), instruction.get(3));
                    case "SUB" -> ArithmeticInstructions.SUB(
                        state, instruction.get(1), instruction.get(2), instruction.get(3));
                    case "MUL" -> ArithmeticInstructions.MUL(
                        state, instruction.get(1), instruction.get(2), instruction.get(3));
                    case "DIV" -> ArithmeticInstructions.DIV(
                        state, instruction.get(1), instruction.get(2), instruction.get(3));

                    // BitwiseInstructions
                    case "AND" -> BitwiseInstructions.AND(
                        state, instruction.get(1), instruction.get(2), instruction.get(3));
                    case "OR" -> BitwiseInstructions.OR(
                        state, instruction.get(1), instruction.get(2), instruction.get(3));
                    case "XOR" -> BitwiseInstructions.XOR(
                        state, instruction.get(1), instruction.get(2), instruction.get(3));
                    case "NOT" -> BitwiseInstructions.NOT(
                        state, instruction.get(1), instruction.get(2));
                    case "SHL" -> BitwiseInstructions.SHL(
                        state, instruction.get(1), instruction.get(2), instruction.get(3));
                    case "SHR" -> BitwiseInstructions.SHR(
                        state, instruction.get(1), instruction.get(2), instruction.get(3));

                    // ComparisonInstructions
                    case "CMP" -> ComparisonInstructions.CMP(
                        state, instruction.get(1), instruction.get(2));

                    // JumpInstructions
                    case "JMP" -> JumpInstructions.JMP(
                        state, instruction.get(1));
                    case "JZ"  -> JumpInstructions.JZ(
                        state, instruction.get(1));
                    case "JN"  -> JumpInstructions.JN(
                        state, instruction.get(1));
                    case "JNZ" -> JumpInstructions.JNZ(
                        state, instruction.get(1));

                    // MemoryInstructions
                    case "LOAD"  -> MemoryInstructions.LOAD(
                        state, instruction.get(1), instruction.get(2));
                    case "STORE" -> MemoryInstructions.STORE(
                        state, instruction.get(1), instruction.get(2));

                    // OutputInstructions
                    case "PRINT" -> OutputInstructions.PRINT(
                        state, instruction.get(1));
                    case "HALT"  -> OutputInstructions.HALT(
                        state);
                    

                    default -> throw new UnknownOpcodeException(name);
};

System.out.println("[Line " + PC + "] " + instruction.get(0)
        + (instruction.size() > 1 ? " " + String.join(", ", instruction.subList(1, instruction.size())) : "")
        + " | " + result);



            } catch (RuntimeException e) {
    System.err.println("Error at line " + PC + ": " + e.getMessage());
    state.setRunning(false);
}
        }

            
    }
}
