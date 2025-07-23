package patterns.architectural.flux.action;

public class Action {
    public enum ActionType { INCREMENTAR, DECREMENTAR, RESET }

    public final ActionType type;

    public Action(ActionType type) {
        this.type = type;
    }
}
