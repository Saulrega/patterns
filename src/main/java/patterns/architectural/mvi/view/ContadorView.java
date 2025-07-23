package patterns.architectural.mvi.view;

import patterns.architectural.mvi.model.ContadorState;

public class ContadorView {
    public void render(ContadorState state) {
        System.out.println(state);
    }
}
