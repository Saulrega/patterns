package patterns.behavioral.command.textEditor;

public class UndoCommand implements Command {

    private final TextEditor editor;

    @Override
    public void execute() {
        this.editor.undo();
    }

    public UndoCommand(TextEditor editor) {
        this.editor = editor;
    }
}
