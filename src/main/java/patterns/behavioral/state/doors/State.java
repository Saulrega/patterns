package patterns.behavioral.state.doors;

public interface State {

    void open() throws InterruptedException;
    void close() throws InterruptedException;
    String getName();
}
