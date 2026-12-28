/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
import java.util.ArrayList;
import java.util.List;

   
public class Program {

    private String name;
    private int requiredMemory;
    private List<Instruction> instructions;

    public Program() {
        this.name = "Untitled";
        this.requiredMemory = 0;
        this.instructions = new ArrayList<>();
    }

    public Program(String name) {
        if (name == null || name.isEmpty()) {
            this.name = "Untitled";
        } else {
            this.name = name;
        }
        this.requiredMemory = 0;
        this.instructions = new ArrayList<>();
    }

    public Program(String name, int requiredMemory) {
        if (name == null || name.isEmpty()) {
            this.name = "Untitled";
        } else {
            this.name = name;
        }
       if (requiredMemory < 0) {
    throw new IllegalArgumentException("Required memory cannot be negative.");
        }
      this.requiredMemory = requiredMemory;
        this.instructions = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getRequiredMemory() {
        return requiredMemory;
    }

    public void addInstruction(Instruction instruction) {
        if (instruction != null) {
            instructions.add(instruction);
        }
    }

    public int getSize() {
        return instructions.size();
    }

    public List<Instruction> getInstructions() {
        return instructions;
    }
}

