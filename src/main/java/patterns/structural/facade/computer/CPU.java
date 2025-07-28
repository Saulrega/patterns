package patterns.structural.facade.computer;

public class CPU {

    public void stopOperations(){
        System.out.println("CPU: Deteniendo operaciones");
    }

    public void jump(int position){
        System.out.println("CPU: Saltando a la posición de memoria " + position);
    }

    public void execute(){
        System.out.println("CPU: Ejecutando instrucciones");
    }
}
