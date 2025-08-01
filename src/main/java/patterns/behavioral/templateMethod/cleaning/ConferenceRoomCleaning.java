package patterns.behavioral.templateMethod.cleaning;

public class ConferenceRoomCleaning extends RoomCleaning{
    @Override
    protected void specificCleaning() {
        System.out.println("Limpiando mesas y organizando sillas.");
    }
}
