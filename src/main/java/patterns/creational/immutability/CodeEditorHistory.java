package patterns.creational.immutability;

import java.util.ArrayList;

public class CodeEditorHistory {
    private ArrayList<CodeEditorState> history = new ArrayList<>();
    private int currentIndex = -1;

    public void save(CodeEditorState state){
        if (this.currentIndex < this.history.size() -1){
            this.history = (ArrayList<CodeEditorState>) this.history.subList(0, currentIndex + 1);
        }
        this.history.add(state);
        this.currentIndex++;
    }

    public CodeEditorState unDo(){
        if (this.currentIndex >0) {
            this.currentIndex--;
            return this.history.get(this.currentIndex);
        }
        return null;
    }


    public CodeEditorState reDo(){
        if (this.currentIndex < this.history.size() -1) {
            this.currentIndex++;
            return this.history.get(this.currentIndex);
        }
        return null;
    }
}
