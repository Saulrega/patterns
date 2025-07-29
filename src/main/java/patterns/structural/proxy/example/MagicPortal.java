package patterns.structural.proxy.example;

public class MagicPortal implements Room {

    private Room room;

    public MagicPortal(Room room) {
        this.room = room;
    }

    @Override
    public void enter(Player player) {
         if (player.getLevel() >= 10){
             this.room.enter(player);
             return;
         }

        System.out.println("Lo siento mucho " + player.getName() +
                ", Para acceder necesitas nivel 10, " +
                "tu nivel actual es " + player.getLevel());
    }

}
