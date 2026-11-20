package com.assembly.core;

import java.io.File;

public class Interpreter {

    File file;

    public Interpreter(File file) {
        this.file=file;
    }
    
    public void run() {
        ProgramState state = new ProgramState(); 

        //call parser

        while (state.isRunning()) {
            
            // fetch instruction using PC

            // update PC
            
            // decode instruction

            // execute instruction

        }
    }
}
