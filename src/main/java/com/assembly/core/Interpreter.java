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
    

    public void run() {
        ProgramState state = new ProgramState(); 
        initializeParamCount();
        

        Parser.checkPath(file);
        Parser.parse(file, state);
        
        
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
            if (instruction.size()-1!=paramCount.get(name)) {
                throw new UnknownOpcodeException(instruction.toString());
            }
            try {
                switch (name) {
                    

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
                }
            } catch (Exception e) {
                throw e;
            }
        }

            
    }
}
