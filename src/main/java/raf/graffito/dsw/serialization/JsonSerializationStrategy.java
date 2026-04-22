package raf.graffito.dsw.serialization;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;

public class JsonSerializationStrategy implements SerializationStrategy {

    private final ObjectMapper mapper;

    public JsonSerializationStrategy() {
        mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    @Override
    public void save(Object root, File file) throws Exception {
        mapper.writeValue(file, root);
    }

    @Override
    public <T> T load(File file, Class<T> rootType) throws Exception {
        return mapper.readValue(file, rootType);
    }
}
