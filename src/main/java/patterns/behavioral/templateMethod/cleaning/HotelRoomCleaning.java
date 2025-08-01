package patterns.behavioral.templateMethod.cleaning;

public class HotelRoomCleaning extends RoomCleaning{
    @Override
    protected void specificCleaning() {
        System.out.println("Haciendo las camas y reponiendo artículos de baño.");
    }
}
