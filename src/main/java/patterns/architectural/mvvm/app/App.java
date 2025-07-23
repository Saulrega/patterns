package patterns.architectural.mvvm.app;

import patterns.architectural.mvvm.model.SesionModel;
import patterns.architectural.mvvm.viewmodel.SesionViewModel;
import patterns.architectural.mvvm.view.SesionConsoleView;

public class App {
    public static void main(String[] args) {
        var model = new SesionModel();
        var viewModel = new SesionViewModel(model);
        var view = new SesionConsoleView();

        view.render(viewModel);
    }
}
