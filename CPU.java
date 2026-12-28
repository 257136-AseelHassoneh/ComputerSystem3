/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
public class CPU {
   
    private int accumulator;
    private int pc;
    public CPU()
    {
        this.accumulator=0;
        this.pc=0;
    }
    public CPU (String model, int corse,double speed,int acc, int pc)
    {
        this.accumulator=acc;
        this.pc=pc;
    }

    public void execute(Program p, RAM ram) throws InvalidInstructionException, InvslifMemoryAddressException {
        accumulator = 0;
        pc = 0;

        while (pc < p.getSize()) {
            Instruction inst = p.getInstructions().get(pc);
            int op = inst.getOpcode();
            int val = inst.getOperand();

            if (op == 1) {
                accumulator = val;
            } else if (op == 2) {
                accumulator += val;
            } else if (op == 3) {
                accumulator -= val;
            } else if (op == 4) {
                if (val == 0) {
                    throw new InvalidInstructionException("Divide by zero");
                }
                accumulator /= val;
            } else if (op == 5) {
                ram.write(val, accumulator);
            } else if (op == 6) {
                System.out.println(accumulator);
            } else if (op == 7) {
                break;
            } else {
                throw new InvalidInstructionException("Bad opcode");
            }
            pc++;
        }
    }
}
