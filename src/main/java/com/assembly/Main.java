package com.assembly;

import java.io.File;

import com.assembly.core.Interpreter;

public class Main {
    public static void main(String[] args) {
        // CHANGE: read the file path from the command line instead of using the hardcoded example
        if (args.length < 1) {
            System.err.println("Usage: java com.assembly.Main <program.txt>");
            return;
        }
        Interpreter interpreter = new Interpreter(new File(args[0]));
        interpreter.run();
    }
}
