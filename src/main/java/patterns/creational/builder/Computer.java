package patterns.creational.builder;

public class Computer{
    public String cpu = "cpu - no defined";
    public String ram = "ram - no defined";
    public String storage = "storage - no defined";
    public String gpu;


    public void displayConfiguration(){
        System.out.println("Configuration of computer");
        System.out.println("CPU: " + this.cpu);
        System.out.println("RAM: " + this.ram);
        System.out.println("Storage: " + this.storage);
        if (gpu != null && !gpu.isEmpty()) System.out.println("GPU: " + this.gpu);
    }

    public Computer() {
    }

    public Computer(String cpu, String ram, String storage, String gpu) {
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.gpu = gpu;
    }
}

