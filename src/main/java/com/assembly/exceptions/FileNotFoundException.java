package com.assembly.exceptions;

public class FileNotFoundException extends RuntimeException {

    public FileNotFoundException(String filePath) {
        super("File not found: " + filePath
                + ". Please provide a valid assembly file.");
    }
}