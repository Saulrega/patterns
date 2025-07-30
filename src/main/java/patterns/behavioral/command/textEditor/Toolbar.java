package patterns.behavioral.command.textEditor;

import java.util.HashMap;
import java.util.Map;

public class Toolbar {

    private final Map<String, Command> commands = new HashMap<>();

    public void setCommand(String button, Command command){
        if(commands.containsKey(button)){
            this.commands.replace(button, command);
            return;
        }

        this.commands.put(button, command);
    }


    public void clickButton(String button){
        if (!commands.containsKey(button)){
            System.out.println("No hay una accion relacionada a este boton");
            return;
        }

        this.commands.get(button).execute();
    }
}
