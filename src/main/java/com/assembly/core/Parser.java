package com.assembly.core;

import java.io.File;

import com.assembly.exceptions.FileNotFoundException;

public class Parser {

    public static void checkPath(File file) throws FileNotFoundException {
        //check assembly file exists or throw exception
    }

    public static void parse(File file, ProgramState state) {
        //go line by line: add instructions to list and labels to map
    }

}
