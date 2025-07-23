package patterns.architectural.bloc;

public class ContadorBloc extends Bloc<ContadorEvent, ContadorState> {

    public ContadorBloc() {
        currentState = new ContadorState(0);
    }

    @Override
    public void dispatch(ContadorEvent event) {
        int valorActual = currentState.getValor();
        switch (event) {
            case INCREMENTAR -> currentState = new ContadorState(valorActual + 1);
            case DECREMENTAR -> currentState = new ContadorState(valorActual - 1);
            case RESET       -> currentState = new ContadorState(0);
        }
        System.out.println("Nuevo estado: " + currentState);
    }
}
