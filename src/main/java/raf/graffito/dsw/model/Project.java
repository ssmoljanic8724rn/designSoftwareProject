package raf.graffito.dsw.model;

import raf.graffito.dsw.message.MessageGenerator;
import raf.graffito.dsw.message.Subscriber;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Project extends GraffNodeComposite implements Subscriber  {

    private String title;
    private String author;
    private int number;
    private File file;
    private boolean dirty;

    public Project() {
        super(null);
    }

    public Project(String name, String author, int number, String title) {
        super(name);
        this.author = author;
        this.number = number;
        this.title = title;
    }

    private List<String> imagePaths = new ArrayList<>();

    public List<String> getImagePaths() { return imagePaths; }

    public void addImagePath(String path) {
        if (path == null || path.isBlank()) return;
        if (!imagePaths.contains(path)) imagePaths.add(path);
        markDirty();
        notifySubscribers(this);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
        notifySubscribers(this);
    }

    public boolean isDirty() { return dirty; }
    public void clearDirty() { dirty = false; }
    public void markDirty() { dirty = true; }

    public File getFile() { return file; }
    public void setFile(File file) { this.file = file; }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
        notifySubscribers(this);
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public void setName(String name) {
        super.setName(name);
        notifySubscribers(this);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        notifySubscribers(this);
    }

    @Override
    public void add(GraffNode node) {


        if (node == null || node.getName() == null || node.getName().isEmpty()) {
            MessageGenerator.getInstance()
                    .generateMessage("Čvor mora imati naziv.", "GREŠKA");
            return;
        }

        if (!(node instanceof Presentation || node instanceof Slide)) {
            MessageGenerator.getInstance()
                    .generateMessage("Project može sadržati samo Presentation ili Slide.", "GREŠKA");
            return;
        }

        super.add(node);
        node.setParent(this);

        if (node instanceof Presentation p) {
            p.addSubscriber(this);
        }

        if (node instanceof Slide) number++;

        MessageGenerator.getInstance()
                .generateMessage("Element uspešno dodat u projekat " + title + ".", "OBAVEŠTENJE");

        notifySubscribers(this);
    }

    @Override
    public void remove(GraffNode node) {
        if (!children.contains(node)) {
            MessageGenerator.getInstance()
                    .generateMessage("Element koji pokušavate da obrišete ne postoji u projektu.", "UPOZORENJE");
            return;
        }
        if (children.size() == 1) {
            MessageGenerator.getInstance()
                    .generateMessage("Projekat mora sadržati bar jednu prezentaciju ili slajd.", "GREŠKA");
            return;
        }

        super.remove(node);

        if (node instanceof Presentation p) {
            p.removeSubscriber(this);
        }

        if (node instanceof Slide) number--;

        MessageGenerator.getInstance()
                .generateMessage("Element uspešno uklonjen iz projekta " + title + ".", "OBAVEŠTENJE");

        notifySubscribers(this);
    }

    @Override
    public GraffNode findByName(String name) {
        return super.findByName(name);
    }

    public List<Presentation> getPresentations() {
        List<Presentation> presentations = new ArrayList<>();
        for (GraffNode child : getChildren()) {
            if (child instanceof Presentation p) {
                presentations.add(p);
            }
        }
        return presentations;
    }


    @Override
    public String toString() {
        return "Project: " + title + " (Autor: " + author + ", Slajdova: " + number + ")";
    }

    @Override
    public void notifySubscribers(Object object) {
        super.notifySubscribers(object);
    }


    @Override
    public void update(Object notification) {
        if (notification instanceof Presentation) {
            notifySubscribers(this);
        }
    }
}
