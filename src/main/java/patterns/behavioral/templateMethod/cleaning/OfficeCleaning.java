package patterns.behavioral.templateMethod.cleaning;

public class OfficeCleaning extends RoomCleaning{
    @Override
    protected void specificCleaning() {
        System.out.println("Limpiando escritorios y organizando documentos.");
    }
}
