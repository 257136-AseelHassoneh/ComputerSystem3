/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package computersystem2;

/**
 *
 * @author mac
 */
import java.util.Scanner;

public class ComputerSystem2 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        Storage hdd = new HDD(512);
        Storage ssd = new SSD(256);

        CPU cpu1 = new CPU("i5", 4, 3.2, 0, 0);
        RAM ram1 = new RAM(16);

        CPU cpu2 = new CPU("i7", 8, 3.8, 0, 0);
        RAM ram2 = new RAM(32);

        Computer pc1 = new Computer("PC1", cpu1, ram1, hdd);
        Computer pc2 = new Computer("PC2", cpu2, ram2, ssd);

        Program exampleProg = new Program("ExampleSpec", 8);
        exampleProg.addInstruction(new Instruction(1, 10, true));
        exampleProg.addInstruction(new Instruction(2, 20, true));
        exampleProg.addInstruction(new Instruction(3, 5, true));
        exampleProg.addInstruction(new Instruction(5, 100, true));
        exampleProg.addInstruction(new Instruction(6, 0, false));
        exampleProg.addInstruction(new Instruction(7, 0, false));

        Program bigProg = new Program("Big", 50);
        bigProg.addInstruction(new Instruction(7, 0, false));

        Program badAddrProg = new Program("BadAddr", 2);
        badAddrProg.addInstruction(new Instruction(1, 7, true));
        badAddrProg.addInstruction(new Instruction(5, 9999, true));
        badAddrProg.addInstruction(new Instruction(7, 0, false));

        while (true) {
            System.out.println("1- Turn On");
            System.out.println("2- Turn Off");
            System.out.println("3- Show Info");
            System.out.println("4- Test RAM & Storage");
            System.out.println("5- Test Replace Parts & Devices");
            System.out.println("6- Exit");
            System.out.println("7- Test Run Program & Exceptions");
            System.out.print("Choice: ");

            int ch = in.nextInt();

            switch (ch) {
                case 1:
                    pc1.powerOn();
                    break;

                case 2:
                    pc1.powerOff();
                    break;

                case 3:
                    pc1.displayComputerInfo();
                    pc2.displayComputerInfo();
                    break;

                case 4:
                    System.out.println("RAM Used: " + ram1.getUsedMemory() + " /n Free: " + ram1.getFreeMemory());
                    ram1.allocate(4);
                    ram1.free(2);
                    System.out.println("RAM Used: " + ram1.getUsedMemory() + " /n Free: " + ram1.getFreeMemory());
                    hdd.displayStorageInfo();
                    hdd.saveData(50);
                    hdd.deleteData(20);
                    hdd.displayStorageInfo();
                    hdd.readData();
                    hdd.writeData();
                    ssd.readData();
                    ssd.writeData();
                    break;

                case 5:
                    System.out.println("Replace while ON  Storage: " + pc1.replaceStorage(ssd) + ", RAM: " + pc1.replaceRAM(ram2) + ", CPU: " + pc1.replaceCPU(cpu2));

                    pc1.powerOff();
                    System.out.println(pc1.replaceStorage(ssd));
                    System.out.println(pc1.replaceRAM(ram2));
                    System.out.println(pc1.replaceCPU(cpu2));

                    Connectable d1 = new Keyboard("KB");
                    Connectable d2 = new Printer("KB2");
                    pc1.connectDevice(d1);
                    pc1.connectDevice(d2);
                    pc1.displayConnectedDevices();
                    pc1.disconnectDevice(d1);
                    pc1.displayConnectedDevices();
                    break;
                case 6:
                    System.exit(0);
                    return;
                case 7:
                    try {
                        pc1.runProgram(exampleProg);
                    } catch (ComputerPoweredOffException | InsufficientMemoryExceptin
                            | InvalidInstructionException | InvslifMemoryAddressException e) {
                        System.out.println(e.getMessage());
                    }

                    pc1.powerOn();

                    try {
                        pc1.runProgram(exampleProg);
                    } catch (ComputerPoweredOffException | InsufficientMemoryExceptin
                            | InvalidInstructionException | InvslifMemoryAddressException e) {
                        System.out.println(e.getMessage());
                    }

                    try {
                        pc1.runProgram(bigProg);
                    } catch (ComputerPoweredOffException | InsufficientMemoryExceptin
                            | InvalidInstructionException | InvslifMemoryAddressException e) {
                        System.out.println(e.getMessage());
                    }

                    try {
                        pc1.runProgram(badAddrProg);
                    } catch (ComputerPoweredOffException | InsufficientMemoryExceptin
                            | InvalidInstructionException | InvslifMemoryAddressException e) {
                        System.out.println(e.getMessage());
                    }

                    System.out.println("Used RAM: " + ram1.getUsedMemory());
                    break;
                default:
                    System.out.println("Not Valid ");
            }
        }
    }
}
