package raf.graffito.dsw.message;

import java.util.ArrayList;
import java.util.List;

public class MessageGenerator implements Publisher{

    private static MessageGenerator instance;

    public static MessageGenerator getInstance(){
        if(instance == null){
            instance = new MessageGenerator();
        }
        return instance;
    }

    private MessageGenerator(){}

    private List<Subscriber> subscribers = new ArrayList<>();

    @Override
    public void addSubscriber(Subscriber subscriber) {
        if (subscribers.contains(subscriber)) {
            return;
        }
        subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(Subscriber subscriber) {
        if (!subscribers.contains(subscriber)) {
            return;
        }
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(Object object) {
        for (Subscriber s : subscribers) {
            s.update(object);
        }
    }

    public void generateMessage(String content, String type) {
        Message message = new Message(content, type);
        notifySubscribers(message);
    }
}
