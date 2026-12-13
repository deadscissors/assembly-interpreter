package com.assembly.core;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import com.assembly.exceptions.FileNotFoundException;

public class Parser {

    /** Throws FileNotFoundException if the file is null or does not exist. */
    public static void checkPath(File file) throws FileNotFoundException {
        if (file == null || !file.exists() || !file.isFile()) {
            String path = (file == null) ? "null" : file.getPath();
            throw new FileNotFoundException(path);
        }
    }

    /**
     * Reads the file line by line:
     *  - instructions are added to state.getInstructions()
     *  - labels are added to state.getLabels() (label -> index of the next instruction)
     *
     * Registers are stored as "Rn" and memory addresses as "Mn".
     */
    public static void parse(File file, ProgramState state) {
        List<String> lines;
        try {
            lines = Files.readAllLines(file.toPath());
        } catch (IOException e) {
            throw new FileNotFoundException(file.getPath());
        }

        List<List<String>> instructions = new ArrayList<>();

        for (String line : lines) {
            // 1. remove comments (everything after ';') and extra spaces
            int commentStart = line.indexOf(';');
            if (commentStart != -1) {
                line = line.substring(0, commentStart);
            }
            line = line.trim();

            // 2. skip empty lines
            if (line.isEmpty()) {
                continue;
            }

            // 3. label line, e.g. "loop:" (an instruction after the colon is also allowed)
            int colon = line.indexOf(':');
            if (colon != -1) {
                String label = line.substring(0, colon).trim();
                state.getLabels().put(label, instructions.size());
                line = line.substring(colon + 1).trim();
                if (line.isEmpty()) {
                    continue;
                }
            }

            // 4. split into tokens: commas and spaces/tabs are separators
            String[] tokens = line.replace(",", " ").trim().split("\\s+");

            List<String> instruction = new ArrayList<>();
            String opcode = tokens[0].toUpperCase();
            instruction.add(opcode);

            for (int i = 1; i < tokens.length; i++) {
                String operand = tokens[i];

                if (operand.matches("(?i)R\\d+")) {
                    // register -> "Rn"
                    operand = operand.toUpperCase();
                } else if ((opcode.equals("LOAD") || opcode.equals("STORE")) && i == 2
                        && !operand.toUpperCase().startsWith("M")) {
                    // memory address given as a number only -> add the 'M'
                    operand = "M" + operand;
                } else if (operand.toUpperCase().startsWith("M") && operand.substring(1).matches("-?\\d+")) {
                    operand = operand.toUpperCase();
                }

                instruction.add(operand);
            }

            instructions.add(instruction);
        }

        state.setInstructions(instructions);
    }

}
