package patterns.behavioral.command.example;

public class FanOnCommand implements Command{

    private final Fan fan;

    public FanOnCommand(Fan fan) {
        this.fan = fan;
    }

    @Override
    public void execute() {
        this.fan.on();
    }
}