package patterns.architectural.mvvm.view;

import patterns.architectural.mvvm.viewmodel.SesionViewModel;

public class SesionConsoleView {
    public void render(SesionViewModel viewModel) {
        viewModel.bind(System.out::println);

        System.out.println("\n🔁 Toggling sesión:");
        viewModel.toggleSesion();
        viewModel.toggleSesion();
        viewModel.toggleSesion();
    }
}
