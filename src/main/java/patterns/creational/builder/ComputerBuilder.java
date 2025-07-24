package patterns.creational.builder;

public class ComputerBuilder{
    private Computer computer;

    public ComputerBuilder() {
        this.computer = new Computer();
    }

    public ComputerBuilder setCPU(String cpu){
        this.computer.cpu = cpu;
        return this;
    }

    public ComputerBuilder setRAM(String ram){
        this.computer.ram = ram;
        return this;
    }

    public ComputerBuilder setStorage(String storage){
        this.computer.storage = storage;
        return this;
    }

    public ComputerBuilder setGPU(String gpu){
        this.computer.gpu = gpu;
        return this;
    }

    public Computer build(){
        return this.computer;
    }
}
