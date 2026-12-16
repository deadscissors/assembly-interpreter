package com.assembly;

import java.io.File;

import com.assembly.core.Interpreter;

public class Main {
    public static void main(String[] args) {
        // CHANGE: read the file path from the command line instead of using the hardcoded example


        String directoryPath = "D:\\CO_ASSEMBLY\\assembly-interpreter\\resources\\tests";

        File directory = new File(directoryPath);

        /*
        if (args.length < 1) {
            System.err.println("Usage: java com.assembly.Main <program.txt>");
            return;
        }
        
        file_path = args[0];

        */


        if (!directory.exists() || !directory.isDirectory()) {
            System.err.println("Invalid directory: " + directoryPath);
            return;
        }

        File[] files = directory.listFiles((dir, name) ->
            name.toLowerCase().endsWith(".txt")
        );

        if (files == null || files.length == 0) {
            System.out.println("No text files found.");
            return;
        }

        for (File file : files) {
            System.out.println("\n==================================");
            System.out.println("Running file: " + file.getName());
            System.out.println("==================================");

            Interpreter interpreter = new Interpreter(file);
            interpreter.run();

            System.out.println("\nFinished: " + file.getName());
        }
    }
}
