/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mac
 */
public class RAM {
   
    private int totalCapacity;
    private int usedMemory;
    private List<Program> programs;
    private int[] memory;

    public RAM(int totalCapacity) {
        this.totalCapacity = totalCapacity;
        this.usedMemory = 0;
        this.programs = new ArrayList<>();
        this.memory = new int[128];
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedMemory() {
        return usedMemory;
    }

    public int getFreeMemory() {
        return totalCapacity - usedMemory;
    }

    public boolean allocate(int size) {
        if (size <= 0 || size > getFreeMemory()) {
            return false;
        }
        usedMemory += size;
        return true;
    }

    public void free(int size) {
        usedMemory -= size;
        if (usedMemory < 0) {
            usedMemory = 0;
        }
    }

    public void write(int address, int value) throws InvslifMemoryAddressException {
        if (address < 0 || address >= memory.length) {
            throw new InvslifMemoryAddressException("Bad address");
        }
        memory[address] = value;
    }

    public int read(int address) throws InvslifMemoryAddressException {
        if (address < 0 || address >= memory.length) {
            throw new InvslifMemoryAddressException("Bad address");
        }
        return memory[address];
    }

}
