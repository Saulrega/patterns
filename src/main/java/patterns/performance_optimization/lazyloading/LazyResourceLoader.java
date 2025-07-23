package patterns.performance_optimization.lazyloading;

public class LazyResourceLoader {
    private HeavyResource resource;

    public void operation() {
        if (resource == null) {
            resource = new HeavyResource(); // Lazy initialization
        }
        resource.operation();
    }
}
