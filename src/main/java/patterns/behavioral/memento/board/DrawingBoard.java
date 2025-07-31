package patterns.behavioral.memento.board;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DrawingBoard {
    private List<String> shapes = new ArrayList<>();

    public DrawingBoard() {
    }

    public void addShape(String shape){
        this.shapes.add(shape);
        System.out.println("Figura agregada: " + shape);
    }

    public void showBoard(){
        if (this.shapes.isEmpty()) System.out.println("Pizarra vacía");
        System.out.println("Pizarra actual: " + String.join(", ", this.shapes));
    }

    public DrawingMemento save(){
        return new DrawingMemento(new ArrayList<>(shapes));
    }

    public void restore(DrawingMemento memento){
        this.shapes =  new ArrayList<>(memento.getShapes());
        System.out.println("\nEstado de la pizarra restaurado");
    }

    public List<String> getShapes() {
        return new ArrayList<>(this.shapes);
    }

}
