package patterns.behavioral.command;

import patterns.behavioral.command.example.*;
import patterns.behavioral.command.textEditor.*;

import java.util.Scanner;

/**
 * ! Patrón Command
 * Este patrón encapsula una solicitud como un objeto, lo que le permite parametrizar otros objetos
 * con diferentes solicitudes, encolar solicitudes, o registrar solicitudes, y soporta operaciones
 * que pueden deshacerse.
 *
 * * Es útil cuando se necesita desacoplar el objeto que invoca  la operación del objeto que
 * sabe cómo realizarla.
 *
 * https://refactoring.guru/es/design-patterns/command
 *
 */
public class CommandApp {

    public static void main(String[] args) {

//        RemoteControl remoteControl = new RemoteControl();
//
//        Light light = new Light();
//        Fan fan = new Fan();
//
//        LightOnCommand lightOnCommand = new LightOnCommand(light);
//        LightOffCommand lightOffCommand = new LightOffCommand(light);
//
//        FanOnCommand fanOnCommand = new FanOnCommand(fan);
//        FanOffCommand fanOffCommand = new FanOffCommand(fan);
//
//        remoteControl.setCommand("1", lightOnCommand);
//        remoteControl.setCommand("2", lightOffCommand);
//
//        remoteControl.setCommand("3", fanOnCommand);
//        remoteControl.setCommand("4", fanOffCommand);
//
//        Scanner scanner = new Scanner(System.in);
//        boolean program = true;
//        do {
//            System.out.println("Presiona un botón del control:\n" +
//                    "1. Encender luz\n" +
//                    "2. Apagar luz\n" +
//                    "3. Encender ventilador\n" +
//                    "4. Apagar ventilador\n\n" +
//                    "Botón:\n");
//
//            String button = scanner.nextLine();
//            remoteControl.pressButton(button);
//
//            System.out.println("\n¿Deseas continuar? (y/n)");
//
//            String cont = scanner.nextLine().toLowerCase();
//            program = cont.equals("y");
//
//        }while (program);


        TextEditor editor = new TextEditor();
        Toolbar toolbar = new Toolbar();

        // Crear comandos para el editor
        CopyCommand copyCommand = new CopyCommand(editor);
        PasteCommand pasteCommand = new PasteCommand(editor);
        UndoCommand undoCommand = new UndoCommand(editor);

        // Asignar comandos a los botones de la barra de herramientas
        toolbar.setCommand("copy", copyCommand);
        toolbar.setCommand("paste", pasteCommand);
        toolbar.setCommand("undo", undoCommand);

        // Simulación de edición de texto
        editor.type("H");
        editor.type("o");
        editor.type("l");
        editor.type("a");
        editor.type(" ");
        editor.type("M");
        editor.type("u");
        editor.type("n");
        editor.type("d");
        editor.type("o");
        editor.type("!");
        System.out.println("Texto actual: " + editor.getText());

        // Usar la barra de herramientas
        System.out.println("\nCopiando texto:");
        toolbar.clickButton("copy");

        System.out.println("\nPegando texto:");
        toolbar.clickButton("paste");

        System.out.println("\nDeshaciendo la última acción:");
        toolbar.clickButton("undo");

        System.out.println("\nDeshaciendo de nuevo:");
        toolbar.clickButton("undo");

        System.out.println("\nTexto final: " + editor.getText());


    }
}
