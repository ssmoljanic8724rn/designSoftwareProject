package raf.graffito.dsw.serialization;

import java.io.File;

public interface SerializationStrategy {
    void save(Object root, File file) throws Exception;
    <T> T load(File file, Class<T> rootType) throws Exception;
}
