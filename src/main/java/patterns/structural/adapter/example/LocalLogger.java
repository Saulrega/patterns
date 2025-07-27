package patterns.structural.adapter.example;

public class LocalLogger {

    private String file;

    public LocalLogger(String file) {
        this.file = file;
    }

    public void writeLog(String msg){
        System.out.println("[" + this.file + " Log] " + msg);
    }

    public void writeError(String msg){
        System.out.println("[" + this.file + " Error] " + msg);
    }

    public void writeWarning(String msg){
        System.out.println("[" + this.file + " Warning] " + msg);
    }
}
