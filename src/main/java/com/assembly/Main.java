package com.assembly;

import java.io.File;
import java.io.FileNotFoundException;

import com.assembly.core.Interpreter;

public class Main {

    private static void runDirectory(File directory) {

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

            runFile(file);

            System.out.println("\nFinished: " + file.getName());
        }
    }

    private static void runFile(File filePath) {


            Interpreter interpreter = new Interpreter(filePath);
            interpreter.run();



    }

    public static void main(String[] args) {
        // CHANGE: read the file path from the command line instead of using the hardcoded example


        File path = new File("D:\\CO_ASSEMBLY\\assembly-interpreter\\resources\\tests");

        /*
        if (args.length < 1) {
            System.err.println("Usage: java com.assembly.Main <program.txt>");
            return;
        }
        
        File path = args[0];

        */

        if (path.isDirectory()) {
            runDirectory(path);
        } else if (path.isFile()) {
            runFile(path);
        } else {
            System.err.println(new FileNotFoundException(path.toString()));
        }

    }
}
