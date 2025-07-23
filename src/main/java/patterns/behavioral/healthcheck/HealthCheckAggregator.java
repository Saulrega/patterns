package patterns.behavioral.healthcheck;

import java.util.List;

public class HealthCheckAggregator {

    private final List<HealthIndicator> componentes;

    public HealthCheckAggregator(List<HealthIndicator> componentes) {
        this.componentes = componentes;
    }

    public void verificarSalud() {
        System.out.println("🔍 Iniciando verificación de salud...");
        boolean todoOk = true;

        for (HealthIndicator componente : componentes) {
            boolean estado = componente.estaSaludable();
            System.out.println("- " + componente.nombre() + ": " + (estado ? "✅ OK" : "❌ ERROR"));
            if (!estado) {
                todoOk = false;
            }
        }

        System.out.println(todoOk ? "🟢 Sistema saludable" : "🔴 Se detectaron fallos");
    }
}

