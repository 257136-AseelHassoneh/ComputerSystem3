/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class Instruction {
    private int opcode;
    private int operand;
    private boolean hasOperand;

    public Instruction(int opcode, int operand, boolean hasOperand) {
        this.opcode = opcode;
        this.operand = operand;
        
    }
    

    public int getOpcode() {
        return opcode;
    }

    public void setOpcode(int opcode) {
        this.opcode = opcode;
    }

    public int getOperand() {
        return operand;
    }

    public void setOperand(int operand) {
        this.operand = operand;
    }

  

    @Override
    public String toString() {
        return "Instruction{" + "opcode=" + opcode + ", operand=" + operand + ", hasOperand=" + hasOperand + '}';
    }

   
}
    

