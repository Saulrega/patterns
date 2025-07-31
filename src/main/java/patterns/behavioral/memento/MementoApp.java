package patterns.behavioral.memento;

import patterns.behavioral.memento.board.DrawingBoard;
import patterns.behavioral.memento.board.History;
import patterns.behavioral.memento.example.Game;
import patterns.behavioral.memento.example.GameHistory;

/**
 * !Patrón Memento
 * Permite capturar y externalizar un estado interno de un objeto, de manera que el objeto pueda
 * ser restaurado a ese estado más tarde.
 *
 * * Es útil cuando se necesita guardar el estado de un objeto para poder volver a él en un futuro.
 *
 * https://refactoring.guru/es/design-patterns/memento
 */
public class MementoApp  {
    public static void main(String[] args) {
//         Game game = new Game();
//         GameHistory history = new GameHistory();
//
//         history.push(game.save());
//
//        game.play(2, 90, "Bosque encantado");
//        history.push(game.save());
//
//        game.play(3, 70, "Cueva Obscura");
//        history.push(game.save());
//
//        game.play(4, 50, "Castillo del Dragón");
//
//        System.out.println("Estado actual");
//        System.out.println("Restaurando estado");
//        game.restore(history.pop());


        DrawingBoard drawingBoard = new DrawingBoard();
        History history = new History();

        // El usuario agrega figuras y guarda el estado en cada paso
        drawingBoard.addShape("Círculo");
        history.push(drawingBoard.save());

        drawingBoard.addShape("Cuadrado");
        history.push(drawingBoard.save());

        drawingBoard.addShape("Triángulo");
        drawingBoard.showBoard(); // Mostrar estado actual de la pizarra

        // Deshacer el último cambio
        drawingBoard.restore(history.pop());
        drawingBoard.showBoard(); // Mostrar estado después de deshacer

        // Deshacer otro cambio
        drawingBoard.restore(history.pop());
        drawingBoard.showBoard(); // Mostrar estado después de deshacer nuevamente
    }
}
