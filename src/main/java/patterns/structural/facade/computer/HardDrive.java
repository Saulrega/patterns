package patterns.structural.facade.computer;

public class HardDrive {

    public String read(int position, int size) {
        System.out.println("HardDrive: Leyendo " + size + " bytes desde la posición " + position);
        return "001010001010100";
    }

    public void close() {
        System.out.println("HardDrive: Deteniendo disco duro.");
    }
}
