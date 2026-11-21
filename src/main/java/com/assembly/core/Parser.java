package com.assembly.core;

import java.io.File;

import com.assembly.exceptions.FileNotFoundException;

public class Parser {

    public static void checkPath(File file) throws FileNotFoundException {
        //check assembly file exists or throw exception
    }

    public static void parse(File file, ProgramState state) {
        //go line by line: add instructions to list and labels to map.
        //Registers should be stored be stored as Rn (where n is the register number).
        //Memory addresses should be stored be stored as Mn (where n is the address number).
        //Note that syntax inputs memory addresses as a number only. you need to add the 'M' manually.
    }

}
