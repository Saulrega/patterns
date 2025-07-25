package patterns.creational.immutability;

public class CodeEditorState {

    public final String content;
    public final int cursorPosition;
    public final boolean unSaveChanges;

    public CodeEditorState(String content, int cursorPosition, boolean unSaveChanges) {
        this.content = content;
        this.cursorPosition = cursorPosition;
        this.unSaveChanges = unSaveChanges;
    }

    public CodeEditorState copyWith(String content, int cursorPosition, Boolean unSaveChanges) {
        return new CodeEditorState(
                content != null ? content : this.content,
                cursorPosition > 0 ? cursorPosition : this.cursorPosition,
                unSaveChanges != null ? unSaveChanges : this.unSaveChanges
        );
    }

    public void displayState(){
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "content='" + content +
                ",\ncursorPosition=" + cursorPosition +
                ",\nunSaveChanges=" + unSaveChanges;
    }
}
