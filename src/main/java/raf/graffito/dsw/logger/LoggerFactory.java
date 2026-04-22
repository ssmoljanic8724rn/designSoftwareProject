package raf.graffito.dsw.logger;

public class LoggerFactory {

    public static Logger createLogger(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Tip logera ne može biti null.");
        }

        if (type.equalsIgnoreCase("console")) {
            return new ConsoleLogger();
        } else if (type.equalsIgnoreCase("file")) {
            return new FileLogger();
        } else {
            throw new IllegalArgumentException("Nepoznat tip logera: " + type);
        }
    }
}
