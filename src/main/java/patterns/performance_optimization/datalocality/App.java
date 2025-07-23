package patterns.performance_optimization.datalocality;

public class App {
    public static void main(String[] args) {
        ParticleArrayProcessor arrayProcessor = new ParticleArrayProcessor();
        arrayProcessor.process();

        ParticleLinkedProcessor linkedProcessor = new ParticleLinkedProcessor();
        linkedProcessor.process();
    }
}
