package raf.graffito.dsw.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import raf.graffito.dsw.message.Publisher;
import raf.graffito.dsw.message.Subscriber;

import java.util.ArrayList;
import java.util.List;






public abstract class GraffNode implements Publisher {

    @JsonIgnore
    protected GraffNode parent;
    protected String name;

    @JsonIgnore
    protected final List<Subscriber> subscribers = new ArrayList<>();

    public GraffNode() {
    }

    public GraffNode(String name) {
        this.name = name;
    }


    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @JsonIgnore
    public GraffNode getParent() { return parent; }

    public void setParent(GraffNode parent) { this.parent = parent; }

    public abstract GraffNode findByName(String name);



    @Override
    public void addSubscriber(Subscriber subscriber) {
        System.out.println("DODAO SUBSCRIBER");
        if (subscriber == null) return;
        if (!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
            System.out.println( subscriber.getClass().getSimpleName() + " subscribed to " + this.getClass().getSimpleName() + " (" + name + ")");
        }
    }

    @Override
    public void removeSubscriber(Subscriber subscriber) {
        if (subscribers.remove(subscriber)) {
            System.out.println( subscriber.getClass().getSimpleName() + " unsubscribed from " + this.getClass().getSimpleName() + " (" + name + ")");
        }
    }

    @Override
    public void notifySubscribers(Object notification) {
        System.out.println("Notifying " + subscribers.size() + " subscriber(s) of " + this.getClass().getSimpleName() + " (" + name + ")");
        for (Subscriber sub : new ArrayList<>(subscribers)) {
            sub.update(notification);
        }
    }
}
