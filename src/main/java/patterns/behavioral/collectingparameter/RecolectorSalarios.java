package patterns.behavioral.collectingparameter;

import java.util.ArrayList;
import java.util.List;

public class RecolectorSalarios {
    public double calcularTotal(Departamento depto) {
        List<Double> salarios = new ArrayList<>();
        depto.recolectarSalarios(salarios);
        return salarios.stream().mapToDouble(Double::doubleValue).sum();
    }
}

