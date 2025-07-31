package patterns.behavioral.memento.board;

import java.util.ArrayList;
import java.util.List;

public class History {
    private List<DrawingMemento> mementos = new ArrayList<>();

    public void push(DrawingMemento memento){
        mementos.add(memento);
    }

    public DrawingMemento pop(){
        if (mementos.isEmpty()) return null;
        return mementos.remove(mementos.size() -1);
    }

}
