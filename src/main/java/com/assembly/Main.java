package com.assembly;

import java.io.File;

import com.assembly.core.Interpreter;

public class Main {
    public static void main(String[] args) {
        String file_path;
        // CHANGE: read the file path from the command line instead of using the hardcoded example
        /*
        if (args.length < 1) {
            System.err.println("Usage: java com.assembly.Main <program.txt>");
            return;
        }
        
        file_path = args[0];

        */

        file_path= "D:\\CO_ASSEMBLY\\assembly-interpreter\\resources\\Example.txt";


        Interpreter interpreter = new Interpreter(new File(file_path));
        interpreter.run();
    }
}
