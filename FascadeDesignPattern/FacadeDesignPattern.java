public class FacadeDesignPattern {

    // ================= SUBSYSTEM 1 =================
    static class CPU {

        public void startCPU() {
            System.out.println("CPU Started");
        }

        public void execute() {
            System.out.println("CPU Executing Instructions");
        }

        public void stopCPU() {
            System.out.println("CPU Stopped");
        }
    }

    // ================= SUBSYSTEM 2 =================
    static class RAM {

        public void loadMemory() {
            System.out.println("RAM Loaded");
        }

        public void clearMemory() {
            System.out.println("RAM Cleared");
        }
    }

    // ================= SUBSYSTEM 3 =================
    static class HardDisk {

        public void readData() {
            System.out.println("Hard Disk Reading Data");
        }

        public void stopDisk() {
            System.out.println("Hard Disk Stopped");
        }
    }

    // ================= FACADE =================
    static class ComputerFacade {

        private CPU cpu;
        private RAM ram;
        private HardDisk hardDisk;

        public ComputerFacade() {

            cpu = new CPU();
            ram = new RAM();
            hardDisk = new HardDisk();
        }

        // Simplified method for starting computer
        public void startComputer() {

            System.out.println("Starting Computer...\n");

            cpu.startCPU();
            ram.loadMemory();
            hardDisk.readData();
            cpu.execute();

            System.out.println("\nComputer Started Successfully");
        }

        // Simplified method for shutting down
        public void shutdownComputer() {

            System.out.println("\nShutting Down Computer...\n");

            cpu.stopCPU();
            ram.clearMemory();
            hardDisk.stopDisk();

            System.out.println("\nComputer Shut Down Successfully");
        }
    }

    // ================= CLIENT =================
    public static void main(String[] args) {

        // Client interacts only with facade
        ComputerFacade computer = new ComputerFacade();

        computer.startComputer();

        computer.shutdownComputer();
    }
}