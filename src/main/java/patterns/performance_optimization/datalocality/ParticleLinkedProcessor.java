package patterns.performance_optimization.datalocality;

import java.util.LinkedList;
import java.util.List;

public class ParticleLinkedProcessor {
    private static class Particle {
        double x, y, z;

        Particle(double x, double y, double z) {
            this.x = x; this.y = y; this.z = z;
        }

        void update() {
            x += 1; y += 1; z += 1;
        }
    }

    public void process() {
        int size = 1_000_000;
        List<Particle> particles = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            particles.add(new Particle(i, i, i));
        }

        long start = System.nanoTime();
        for (Particle p : particles) {
            p.update();
        }
        long duration = System.nanoTime() - start;
        System.out.println("LinkedList processing duration: " + (duration / 1_000_000) + " ms");
    }
}
