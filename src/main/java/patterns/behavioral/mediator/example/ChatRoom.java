package patterns.behavioral.mediator.example;


import java.util.ArrayList;
import java.util.List;

public class ChatRoom {
    private final List<User> users = new ArrayList<>();
    private String title;

    public ChatRoom(String title) {
        this.title = title;
    }

    public void  addUser(User user){
        this.users.add(user);
    }

    public void  sendMessage(User sender, String message){
        for (User user : this.users
                .stream()
                .filter(user -> user != sender)
                .toList()){
            user.receiveMessage(sender, message);
        }
    }
}
