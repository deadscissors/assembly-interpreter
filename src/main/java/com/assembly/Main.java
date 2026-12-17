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
        // command for passing args array:
        // mvn exec:java "-Dexec.mainClass=com.assembly.Main" "-Dexec.args=<PATH>"

        File path = new File("D:\\CO_ASSEMBLY\\assembly-interpreter\\resources\\tests");

        if (args.length > 0) {
            path = new File(args[0]);
        }
        

        if (path.isDirectory()) {
            runDirectory(path);
        } else if (path.isFile()) {
            runFile(path);
        } else {
            System.err.println(new FileNotFoundException(path.toString()));
        }

    }
}
