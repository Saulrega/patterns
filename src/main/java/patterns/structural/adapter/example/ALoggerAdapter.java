package patterns.structural.adapter.example;

abstract class ALoggerAdapter {
    String file;

    public abstract void writeLog(String msg);
    public abstract void writeWarning(String msg);
    public abstract void writeError(String msg);

}
