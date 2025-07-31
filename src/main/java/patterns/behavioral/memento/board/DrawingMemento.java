package patterns.behavioral.memento.board;

import java.util.ArrayList;
import java.util.List;

public class DrawingMemento {
    private List<String> shapes;

    public DrawingMemento(List<String> shapes) {
        this.shapes = new ArrayList<>(shapes);
    }

    public List<String> getShapes() {
        return new ArrayList<>(this.shapes);
    }
}
