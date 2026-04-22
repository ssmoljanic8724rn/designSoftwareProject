package raf.graffito.dsw.logger;

import raf.graffito.dsw.message.Message;
import raf.graffito.dsw.message.Subscriber;

public interface Logger extends Subscriber {

    void log(Message message);
}
