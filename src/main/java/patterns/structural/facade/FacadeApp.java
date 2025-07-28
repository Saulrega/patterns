package patterns.structural.facade;

import patterns.structural.facade.computer.CPU;
import patterns.structural.facade.computer.ComputerFacade;
import patterns.structural.facade.computer.HardDrive;
import patterns.structural.facade.computer.Memory;
import patterns.structural.facade.example.*;

/**
 * ! Patrón Facade
 * Este patrón proporciona una interfaz unificada para un conjunto de interfaces
 * en un subsistema.
 *
 * Facade define una interfaz de nivel más alto que hace que el subsistema
 * sea más fácil de usar.
 *
 * * Es útil cuando un subsistema es complejo o difícil de entender para
 * * proporcionar una interfaz simplificada para el cliente.
 *
 * https://refactoring.guru/es/design-patterns/facade
 */
public class FacadeApp {

    public static void main(String[] args) {

        HomeTheaterFacade theaterFacade = new HomeTheaterFacade(
                new Projector(),
                new SoundSystem(),
                new VideoPlayer(),
                new PopCornMaker()
        );

        theaterFacade.watchMovie("Superman");

        theaterFacade.endWatchingMovie();


        ComputerFacade computer = new ComputerFacade();

        computer.startComputer();

        computer.shutDownComputer();

    }
}
