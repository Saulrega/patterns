package patterns.structural.facade.computer;

public class ComputerFacade {

    private final CPU cpu = new CPU();
    private final HardDrive hardDrive = new HardDrive();
    private final Memory memory = new Memory();

    public ComputerFacade() {
    }

    public void startComputer(){
        System.out.println("\nIniciando la computadora...");

        this.memory.load(0, this.hardDrive.read(0, 1024));
        this.cpu.jump(0);
        this.cpu.execute();

        System.out.println("Computadora lista para usar.");
    }

    public void shutDownComputer(){
        System.out.println("\nApagando la computadora...");
        System.out.println("Cerrando procesos y guardando datos...");

        this.cpu.stopOperations();
        this.memory.free();
        this.hardDrive.close();

        System.out.println("Computadora apagada");
    }
}
