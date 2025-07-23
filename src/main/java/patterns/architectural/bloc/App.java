package patterns.architectural.bloc;

public class App {
    public static void main(String[] args) {
        ContadorBloc bloc = new ContadorBloc();

        bloc.dispatch(ContadorEvent.INCREMENTAR);
        bloc.dispatch(ContadorEvent.INCREMENTAR);
        bloc.dispatch(ContadorEvent.DECREMENTAR);
        bloc.dispatch(ContadorEvent.RESET);
    }
}
