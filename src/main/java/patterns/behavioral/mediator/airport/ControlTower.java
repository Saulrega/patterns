package patterns.behavioral.mediator.airport;

import java.util.ArrayList;
import java.util.List;

public class ControlTower implements Mediator{

    private final List<Component> airplanes = new ArrayList<>();

    @Override
    public void registerComponent(Component airplane) {
        this.airplanes.add(airplane);
    }

    @Override
    public void sendMessage(Component sender, String message) {
        airplanes.stream()
                .filter(airplane -> airplane != sender)
                .forEach(airplane -> airplane.receiveMessage(sender, message));
    }

    public void requestIn(Component airplane){
        System.out.println("\nTorre de control: Permiso de aterrizaje concedido a: " + airplane.getId());
        this.sendMessage(airplane, airplane.getId() + " está aterrizando");
    }

    public void requestOff(Component airplane){
        System.out.println("\nTorre de control: Permiso de despegue concedido a: " + airplane.getId());
        this.sendMessage(airplane, airplane.getId() + " está despegando");
    }
}
