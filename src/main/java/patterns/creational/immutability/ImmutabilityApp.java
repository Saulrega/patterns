package patterns.creational.immutability;

import java.util.Optional;

/**
 * ! Inmutabilidad con copia
 * Aunque la inmutabilidad es una buena práctica, no siempre es posible.
 * En estos casos, se puede hacer una copia del objeto y modificar la copia.
 *
 * Es útil para mantener un historial de estados en aplicaciones interactivas.
 *
 */
public class ImmutabilityApp {

    public static void main(String[] args) {
//        CodeEditorHistory history = new CodeEditorHistory();
//        CodeEditorState state = new CodeEditorState("System.out.println('Hola mundo');", 2, false);
//
//        history.save(state);
//        System.out.println("Estado inicial: ");
//        state.displayState();
//
//
//        state = state.copyWith("System.out.println('Hola mundo');\nSystem.out.println('Nueva linea');",
//                3,
//                true);
//        history.save(state);
//        System.out.println("-----------");
//        System.out.println("Despues del primer cambio: ");
//        state.displayState();
//
//
//
//        state = state.copyWith(null,
//                5,
//                null);
//        history.save(state);
//        System.out.println("-----------");
//        System.out.println("Despues de mover el cursor: ");
//        state.displayState();
//
//        System.out.println("-----------");
//        System.out.println("Despues del Undo");
//        state = history.unDo();
//        if (state!=null) state.displayState();
//
//        System.out.println("-----------");
//        System.out.println("Despues del Redo");
//        state = history.reDo();
//        if (state!=null) state.displayState();
//
//        System.out.println("-----------");
//        System.out.println("Despues del Undo 2");
//        state = history.unDo();
//        if (state!=null) state.displayState();


        Player player = new Player("Saúl", 0, 1);
        System.out.println("Estado inicial");
        player.displayState();

        player = player.copyWith(null, 10, 0);
        System.out.println("-------");
        System.out.println("Despues de incrementar el puntaje");
        player.displayState();

        player = player.copyWith(null, 0, 2);
        System.out.println("-------");
        System.out.println("Despues de incrementar el nivel");
        player.displayState();

        player = player.copyWith("Juan", 0, 0);
        System.out.println("-------");
        System.out.println("Despues de modificar el nombre");
        player.displayState();
    }
}
