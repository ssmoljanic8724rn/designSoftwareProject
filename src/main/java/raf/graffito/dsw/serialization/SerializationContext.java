package raf.graffito.dsw.serialization;

import java.io.File;

public class SerializationContext {

    private SerializationStrategy strategy;

    public SerializationContext(SerializationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SerializationStrategy strategy) {
        this.strategy = strategy;
    }

    public void save(Object root, File file) throws Exception {
        strategy.save(root, file);
    }

    public <T> T load(File file, Class<T> type) throws Exception {
        return strategy.load(file, type);
    }
}
