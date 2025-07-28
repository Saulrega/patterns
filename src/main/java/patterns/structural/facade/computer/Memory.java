package patterns.structural.facade.computer;

public class Memory {

    public void load(int position, String data){
        System.out.println("Memory: Cargando datos en la posición " + position + " " + data);
    }

    public void free(){
        System.out.println("Memory: Liberando memoria.");
    }
}
