package patterns.structural.adapter.example;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerAdapter extends ALoggerAdapter{

    private static final Logger LOGGER = LogManager.getLogger(LoggerAdapter.class);

    public LoggerAdapter(String file) {
        this.file = file;
    }

    @Override
    public void writeLog(String msg) {
        LOGGER.info("[" + this.file + " Log] " + msg);
    }

    @Override
    public void writeWarning(String msg) {
        LOGGER.warn("[" + this.file + " Warning] " + msg);
    }

    @Override
    public void writeError(String msg) {
        LOGGER.error("[" + this.file + " Error] " + msg);
    }
}
