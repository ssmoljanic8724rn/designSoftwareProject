package raf.graffito.dsw.model;

import raf.graffito.dsw.message.MessageGenerator;

public class Workspace extends GraffNodeComposite{

    public Workspace(String name) {
        super(name);
    }

    @Override
    public void add(GraffNode node) {
        if (!(node instanceof Project)) {
            MessageGenerator.getInstance()
                    .generateMessage("Workspace može sadržati samo Project.", "GREŠKA");
            return;
        }
        node.setParent(this);
        super.add(node);


        MessageGenerator.getInstance()
                .generateMessage("Projekat uspešno dodat u Workspace.", "OBAVEŠTENJE");

        notifySubscribers(node);
    }

    @Override
    public void remove(GraffNode node) {

        if (node == this) {
            MessageGenerator.getInstance()
                    .generateMessage("Workspace se ne može obrisati.", "GREŠKA");
            return;
        }

        if (!(node instanceof Project)) {
            MessageGenerator.getInstance()
                    .generateMessage("NODE_CANNOT_BE_DELETED: Workspace ne može obrisati element koji nije projekat.", "GREŠKA");
            return;
        }

        if (!children.contains(node)) {
            MessageGenerator.getInstance()
                    .generateMessage("Projekat koji pokušavate da obrišete ne postoji u Workspace-u.", "UPOZORENJE");
            return;
        }

        node.notifySubscribers(this);

        super.remove(node);

        MessageGenerator.getInstance()
                .generateMessage("Projekat uspešno uklonjen iz Workspace-a.", "OBAVEŠTENJE");

        notifySubscribers(this);
    }

    @Override
    public GraffNode findByName(String name) {
        return super.findByName(name);
    }

    @Override
    public String toString() {
        return "Workspace: " + name;
    }


    @Override
    public void notifySubscribers(Object object) {
        super.notifySubscribers(object);
    }
}
