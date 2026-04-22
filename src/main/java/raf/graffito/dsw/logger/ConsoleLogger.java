package raf.graffito.dsw.logger;

import raf.graffito.dsw.message.Message;

public class ConsoleLogger implements Logger {
    @Override
    public void update(Object message) {
        if (message instanceof Message msg) {
            log(msg);
        }
    }

    @Override
    public void log(Message message) {
        System.out.println(message.toString());
    }
}
