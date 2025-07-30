package patterns.behavioral.command.textEditor;

public class PasteCommand implements Command {

    private final TextEditor editor;

    @Override
    public void execute() {
        this.editor.paste();
    }

    public PasteCommand(TextEditor editor) {
        this.editor = editor;
    }
}
