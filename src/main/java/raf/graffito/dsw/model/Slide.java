package raf.graffito.dsw.model;

import raf.graffito.dsw.message.MessageGenerator;

import java.util.ArrayList;
import java.util.List;

public class Slide extends GraffNodeComposite {


    private String content;

    public Slide() {
        super(null);
    }

    public Slide(String name, String content) {
        super(name);
        this.content = content;
    }


    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void addElement(SlideElement slideElement) {
        if (slideElement == null) return;

        super.add(slideElement);
        notifySubscribers(this);
    }


    public void removeElement(SlideElement slideElement) {
        if (slideElement == null) return;

        super.remove(slideElement);
        notifySubscribers(this);
    }


    public List<SlideElement> getElements() {
        List<SlideElement> result = new ArrayList<>();

        for (GraffNode child : super.getChildren()) {
            if (child instanceof SlideElement) {
                result.add((SlideElement) child);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "Slide: " + name + (content != null ? " (" + content + ")" : "");
    }
}
