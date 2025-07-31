package patterns.behavioral.mediator.example;

public class User {

    private final String username;
    private final ChatRoom chatRoom;

    public User(String username, ChatRoom chatRoom) {
        this.username = username;
        this.chatRoom = chatRoom;

        chatRoom.addUser(this);
    }

    public void sendMessage(String message){
        System.out.println( "\n" + this.username + " envia: " + message);
        this.chatRoom.sendMessage(this, message);
    }

    public void receiveMessage(User sender, String message){
        System.out.println( "\n" + this.username + " recibe de " + sender.username + ": " + message);
    }
}
