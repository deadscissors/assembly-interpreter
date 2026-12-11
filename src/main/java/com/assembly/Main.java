package com.assembly;

import com.assembly.core.Interpreter;

public class Main 
{
    public static void main(String[] args) {
        //Interpreter interpreter = new Interpreter(new File(args[0]));
        Interpreter interpreter = new Interpreter();
        interpreter.run();
    }
}
