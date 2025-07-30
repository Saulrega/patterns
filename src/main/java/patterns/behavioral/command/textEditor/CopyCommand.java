package patterns.behavioral.command.textEditor;

public class CopyCommand implements Command{

    private final TextEditor editor;

    @Override
    public void execute() {
        this.editor.copy();
    }

    public CopyCommand(TextEditor editor) {
        this.editor = editor;
    }
}
