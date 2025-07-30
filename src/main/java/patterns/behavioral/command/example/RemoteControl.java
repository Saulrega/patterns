package patterns.behavioral.command.example;

import java.util.HashMap;

public class RemoteControl {

    private final HashMap<String, Command> commands = new HashMap<>();

    public void setCommand(String button, Command command){
        if (commands.containsKey(button)) {
            commands.replace(button, command);
            return;
        }

        commands.put(button, command);
    }

    public void pressButton(String button){
        if (!commands.containsKey(button)){
            System.out.println("No se ha accionado ninguna acción a este botón");
            return;
        }

        this.commands.get(button).execute();
    }

}
