package raf.graffito.dsw.model;

import raf.graffito.dsw.message.MessageGenerator;

public class Presentation extends GraffNodeComposite{


    public Presentation() {
        super(null);
    }

    public Presentation(String name) {
        super(name);
    }

    @Override
    public void add(GraffNode node) {
        if (!(node instanceof Slide)) {
            MessageGenerator.getInstance()
                    .generateMessage("Presentation može sadržati samo Slide.", "GREŠKA");
            return;
        }
        super.add(node);
        MessageGenerator.getInstance()
                .generateMessage("Slajd uspešno dodat u prezentaciju " + name + ".", "OBAVEŠTENJE");

        notifySubscribers(this);

    }

    @Override
    public void remove(GraffNode node) {
        if (!(node instanceof Slide)) {
            MessageGenerator.getInstance()
                    .generateMessage("Presentation ne može obrisati čvor koji nije Slide.", "GREŠKA");
            return;
        }

        if (!children.contains(node)) {
            MessageGenerator.getInstance()
                    .generateMessage("Slajd koji pokušavate da obrišete ne postoji u ovoj prezentaciji.", "UPOZORENJE");
            return;
        }

        super.remove(node);
        MessageGenerator.getInstance()
                .generateMessage("Slajd uspešno uklonjen iz prezentacije " + name + ".", "OBAVEŠTENJE");

        notifySubscribers(this);

    }

    @Override
    public GraffNode findByName(String name) {
        return super.findByName(name);
    }

    @Override
    public String toString() {
        return "Presentation: " + name;
    }

    @Override
    public void setName(String name) {
        super.setName(name);

        notifySubscribers(this);
    }




}
