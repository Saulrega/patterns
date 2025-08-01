package patterns.behavioral.templateMethod.cleaning;

public abstract class RoomCleaning {

    // Método plantilla: define el flujo general
    public void cleanRoom() {
        this.enterRoom();
        this.collectTrash();
        this.specificCleaning();
        this.disinfectSurfaces();
        this.exitRoom();
        
        System.out.println("Limpieza terminada.\n");
    }

    // Pasos comunes
    private void enterRoom(){
        System.out.println("Entrando a la habitación...");
    }

    private void collectTrash() {
        System.out.println("Recogiendo la basura...");
    }

    private void disinfectSurfaces() {
        System.out.println("Desinfectando superficies...");
    }

    private void exitRoom() {
        System.out.println("Saliendo de la habitación y marcándola como limpia.");
    }

    protected abstract void specificCleaning();
}
