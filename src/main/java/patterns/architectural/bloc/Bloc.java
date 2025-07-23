package patterns.architectural.bloc;

public abstract class Bloc<EVENT, STATE> {
    protected STATE currentState;

    public STATE getCurrentState() {
        return currentState;
    }

    public abstract void dispatch(EVENT event);
}
