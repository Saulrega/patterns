package patterns.behavioral.command.textEditor;

import java.util.ArrayList;

public class TextEditor {
    private String text= "";
    private String clipboard = "";
    private ArrayList<String> history = new ArrayList<>();

    // Agregar texto al editor
    public void type(String text) {
        this.history.add(this.text);
        this.text += text;
    }

    // Copiar el texto actual
    public void copy(){
        this.clipboard = this.text;
        System.out.println("Texto copiado al portapapeles: " + this.clipboard);
    }

    // Pegar el texto del portapapeles
    public void paste() {
        this.history.add(this.text); // Guardar estado antes de pegar
        this.text += this.clipboard;
        System.out.println("Texto después de pegar:\n" + this.text);
    }

    // Deshacer la última acción
    public void undo() {
        if (!this.history.isEmpty()) {
            this.text = this.history.remove(this.history.size() -1);
            System.out.println("Texto después de deshacer: \n" + this.text);
            return;
        }

        System.out.println("No hay nada para deshacer.");
    }

    // Mostrar el texto actual
    public String getText() {
        return this.text;
    }
}
