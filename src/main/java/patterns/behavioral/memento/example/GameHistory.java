package patterns.behavioral.memento.example;

import java.util.ArrayList;
import java.util.List;

public class GameHistory {

    private List<GameMemento> mementos = new ArrayList<>();

    public GameHistory() {
    }

    public void push(GameMemento memento){
        this.mementos.add(memento);
    }

    public GameMemento pop(){
        if (this.mementos.isEmpty()) return null;
        return this.mementos.remove(
                this.mementos.size() -1
        );
    }
}
