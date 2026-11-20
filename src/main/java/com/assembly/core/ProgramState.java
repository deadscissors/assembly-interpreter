package com.assembly.core;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.assembly.exceptions.InvalidMemoryAddressException;
import com.assembly.exceptions.InvalidRegisterNameException;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProgramState {

    private int registersCount = 8;
    private int memorySize = 256;

    private int[] registers = new int[registersCount];
    private int[] memory = new int[memorySize];
    private boolean zeroFlag = false, negativeFlag = false;
    private int programCounter = 0;
    private List<List<String>> instructions = new ArrayList<>();;
    private Map<String, Integer> labels = new HashMap<>();
    
    private boolean running = true;

    public int incrementPC(){
        return ++programCounter;
    }

    public void setRegister(int index, int value) throws InvalidRegisterNameException{
        if ((index>=registersCount) || ((index<0)))
            throw new InvalidRegisterNameException("R"+index);

        registers[index] = value;
    }

    public void setMemory(int index, int value) throws InvalidMemoryAddressException{
        if ((index>=memorySize) || ((index<0)))
            throw new InvalidMemoryAddressException(index);

        memory[index] = value;
    }

}
