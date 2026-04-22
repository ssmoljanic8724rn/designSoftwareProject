package raf.graffito.dsw.logger;

import raf.graffito.dsw.message.Message;

import java.io.FileWriter;
import java.io.IOException;

public class FileLogger implements Logger {

    @Override
    public void update(Object message) {
        if (message instanceof Message msg) {
            log(msg);
        }
    }

    @Override
    public void log(Message message) {
        try (FileWriter writer = new FileWriter("src/main/resources/log.txt", true)) {
            writer.write(message.toString() + System.lineSeparator());
        } catch (IOException e) {
            System.err.println("Neuspelo upisivanje u log.txt: " + e.getMessage());
        }
    }
}
