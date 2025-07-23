package patterns.structural.dynamicproxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class LoggingHandler implements InvocationHandler {
    private final Object target;

    public LoggingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("[LOG] Llamando a: " + method.getName());
        Object result = method.invoke(target, args);
        System.out.println("[LOG] Terminó: " + method.getName());
        return result;
    }
}
