package raf.graffito.dsw.gui.swing.tree;

import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.gui.swing.tree.model.GraffTreeItem;
import raf.graffito.dsw.gui.swing.tree.view.GraffTreeView;
import raf.graffito.dsw.message.MessageGenerator;
import raf.graffito.dsw.message.Subscriber;
import raf.graffito.dsw.model.*;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;

public class GraffTreeImpl implements GraffTree, Subscriber {

    private GraffTreeView treeView;
    private DefaultTreeModel treeModel;
    private GraffTreeItem root;

    @Override
    public GraffTreeView generateTree(Workspace workspace) {
        root = new GraffTreeItem(workspace);
        treeModel = new DefaultTreeModel(root);
        treeView = new GraffTreeView(treeModel);


        return treeView;
    }

    @Override
    public void addChild(GraffTreeItem parent) {

        if (parent == null) {
            MessageGenerator.getInstance()
                    .generateMessage("Nijedan čvor nije selektovan.", "GREŠKA");
            return;
        }

        if (!(parent.getGraffNode() instanceof GraffNodeComposite)) {
            return;
        }

        GraffNode parentNode = parent.getGraffNode();
        GraffNodeComposite composite = (GraffNodeComposite) parentNode;

        GraffNode child = null;
        GraffRepository repository = ApplicationFramework.getInstance().getGraffRepository();


        if (parentNode instanceof Workspace) {
            child = repository.getProjectFactory().create(parentNode);
        }


        else if (parentNode instanceof Presentation) {
            child = repository.getSlideFactory().create(parentNode);
        }

        else if (parentNode instanceof Project) {

            Object[] options = {"Presentation", "Slide", "Odustani"};
            int choice = JOptionPane.showOptionDialog(
                    null,
                    "Šta želiš da dodaš u projekat?",
                    "Dodaj element",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == 0) {
                child = repository.getPresentationFactory().create(parentNode);
            } else if (choice == 1) {
                child = repository.getSlideFactory().create(parentNode);
            } else {
                return;
            }
        } else {
            return;
        }

        if (child == null)
            return;


        composite.add(child);


        GraffTreeItem childItem = new GraffTreeItem(child);
        parent.add(childItem);


        if (child instanceof Slide slide) {
            slide.addSubscriber(this);
        }

        treeView.expandPath(treeView.getSelectionPath());
        treeView.updateUI();
    }

    @Override
    public void removeChild(GraffTreeItem selected) {

        if (selected == null) {
            MessageGenerator.getInstance()
                    .generateMessage("Nijedan čvor nije selektovan.", "GREŠKA");
            return;
        }

        GraffNode node = selected.getGraffNode();
        GraffTreeItem parentItem = (GraffTreeItem) selected.getParent();

        if (parentItem == null) {
            if (node instanceof Workspace workspace)
                workspace.remove(node);
            return;
        }

        GraffNode parentNode = parentItem.getGraffNode();

        if (node instanceof Presentation && parentNode instanceof Project parentProject) {
            int presentations = 0;
            for (GraffNode child : parentProject.getChildren()) {
                if (child instanceof Presentation) presentations++;
            }
            if (presentations <= 1) {
                MessageGenerator.getInstance()
                        .generateMessage("Mora da ostane bar jedna prezentacija u projektu.", "GREŠKA");
                return;
            }
        }

        if (parentNode instanceof GraffNodeComposite)
            ((GraffNodeComposite) parentNode).remove(node);

        ((DefaultTreeModel) treeView.getModel()).removeNodeFromParent(selected);
        treeView.updateUI();
    }

    @Override
    public void renameNode(GraffTreeItem item) {
        if (item == null) {
            MessageGenerator.getInstance()
                    .generateMessage("Nijedan čvor nije selektovan.", "GREŠKA");
            return;
        }

        GraffNode node = item.getGraffNode();
        if (node instanceof Workspace) {
            MessageGenerator.getInstance()
                    .generateMessage("Workspace se ne može preimenovati.", "GREŠKA");
            return;
        }
        if (node == null) return;

        String currentName = node.getName();
        String newName = JOptionPane.showInputDialog(
                null,
                "Unesi novo ime:",
                currentName
        );

        if (newName == null) return;
        newName = newName.trim();
        if (newName.isEmpty() || newName.equals(currentName)) {
            return;
        }

        GraffNode parent = node.getParent();

        if (parent instanceof GraffNodeComposite composite) {
            for (GraffNode sibling : composite.getChildren()) {
                if (sibling != node && newName.equals(sibling.getName())) {
                    MessageGenerator.getInstance()
                            .generateMessage("Čvor sa imenom '" + newName +
                                    "' već postoji u ovom direktorijumu.", "GREŠKA");
                    return;
                }
            }
        }

        node.setName(newName);
        treeModel.nodeChanged(item);
    }

    @Override
    public GraffTreeItem getSelectedNode() {
        return (GraffTreeItem) treeView.getLastSelectedPathComponent();
    }

    public GraffNode createChild(GraffTreeItem parent) {
        return ApplicationFramework.getInstance()
                .getGraffRepository()
                .getGraffNodeFactory()
                .create(parent.getGraffNode());
    }

    public GraffTreeView getTree() {
        return treeView;
    }



    @Override
    public void update(Object notification) {

        if (notification instanceof Slide slide) {
            refreshSlideNode(slide);
        }
    }


    private void refreshSlideNode(Slide slide) {
        if (treeView == null || treeView.getModel() == null) {
            return;
        }

        GraffTreeItem rootItem = (GraffTreeItem) treeView.getModel().getRoot();
        GraffTreeItem slideItem = findItemForNode(rootItem, slide);
        if (slideItem == null) {
            return;
        }


        slideItem.removeAllChildren();


        for (GraffNode child : slide.getChildren()) {
            if (child instanceof SlideElement) {
                GraffTreeItem elItem = new GraffTreeItem(child);
                slideItem.add(elItem);
            }
        }

        ((DefaultTreeModel) treeView.getModel()).nodeStructureChanged(slideItem);
    }


    private GraffTreeItem findItemForNode(GraffTreeItem current, GraffNode target) {
        if (current.getGraffNode() == target) {
            return current;
        }

        for (int i = 0; i < current.getChildCount(); i++) {
            GraffTreeItem child = (GraffTreeItem) current.getChildAt(i);
            GraffTreeItem found = findItemForNode(child, target);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    public Workspace getWorkspaceFromRoot(){
        if(root == null)
            return null;

        GraffNode n = root.getGraffNode();
        return (n instanceof Workspace ws) ?  ws : null;
    }

    public void loadProject(Project loaded)
    {
        if(loaded == null)
            return;

        Workspace ws = getWorkspaceFromRoot();
        if (ws == null)
            return;

        ws.getChildren().clear();

        ws.add(loaded);

        rebuildTreeFromWorkspace(ws);
    }

    public void rebuildTreeFromWorkspace(Workspace ws) {
        root.removeAllChildren();

        for (GraffNode child : ws.getChildren()) {
            root.add(buildItemRecursively(child));
        }

        treeModel.nodeStructureChanged(root);
        treeView.expandRow(0);
        treeView.updateUI();
    }

    private GraffTreeItem buildItemRecursively(GraffNode node) {
        GraffTreeItem item = new GraffTreeItem(node);

        if (node instanceof GraffNodeComposite composite) {
            for (GraffNode c : composite.getChildren()) {
                item.add(buildItemRecursively(c));
            }
        }

        if (node instanceof Slide slide) {
            slide.addSubscriber(this);
        }

        return item;
    }

    public GraffTreeItem getRoot() {
        return root;
    }

    public void setRoot(GraffTreeItem root) {
        this.root = root;
    }

    public DefaultTreeModel getTreeModel() {
        return treeModel;
    }

    public void setTreeModel(DefaultTreeModel treeModel) {
        this.treeModel = treeModel;
    }

    public GraffTreeView getTreeView() {
        return treeView;
    }

    public void setTreeView(GraffTreeView treeView) {
        this.treeView = treeView;
    }
    public Workspace getWorkspace() {
        return (Workspace) treeModel.getRoot();
    }
    public void reloadTree() {
        treeModel.reload();
    }
}
