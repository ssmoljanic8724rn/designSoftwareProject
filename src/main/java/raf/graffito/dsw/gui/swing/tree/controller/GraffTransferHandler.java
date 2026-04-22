package raf.graffito.dsw.gui.swing.tree.controller;

import raf.graffito.dsw.gui.swing.tree.model.GraffTreeItem;
import raf.graffito.dsw.model.Presentation;
import raf.graffito.dsw.model.Slide;

import javax.swing.*;
import javax.swing.tree.*;
import java.awt.datatransfer.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;


public class GraffTransferHandler extends TransferHandler {

    private final DataFlavor nodesFlavor;
    private final DataFlavor[] flavors;
    private DefaultMutableTreeNode draggedNode;
    private DefaultMutableTreeNode sourceParent;

    public GraffTransferHandler() {
        try {
            String mime = DataFlavor.javaJVMLocalObjectMimeType +
                    ";class=\"" + DefaultMutableTreeNode.class.getName() + "\"";
            nodesFlavor = new DataFlavor(mime);
            flavors = new DataFlavor[]{nodesFlavor};
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("DataFlavor init error", e);
        }
    }

    @Override
    public int getSourceActions(JComponent c) {
        return MOVE;
    }

    @Override
    protected Transferable createTransferable(JComponent c) {
        JTree tree = (JTree) c;
        TreePath path = tree.getSelectionPath();
        if (path == null) return null;

        DefaultMutableTreeNode node = (DefaultMutableTreeNode) path.getLastPathComponent();
        if (!(node instanceof GraffTreeItem item)) return null;
        if (!(item.getGraffNode() instanceof Slide)) return null;

        DefaultMutableTreeNode parent = (DefaultMutableTreeNode) node.getParent();
        if (!(parent instanceof GraffTreeItem parentItem)) return null;
        if (!(parentItem.getGraffNode() instanceof Presentation)) return null;

        draggedNode = node;
        sourceParent = parent;

        return new NodesTransferable(node, nodesFlavor);
    }

    @Override
    public boolean canImport(TransferSupport support) {
        if (!support.isDrop()) return false;
        if (!support.isDataFlavorSupported(nodesFlavor)) return false;

        support.setShowDropLocation(true); // prikaz markera

        JTree.DropLocation dl = (JTree.DropLocation) support.getDropLocation();
        TreePath destPath = dl.getPath();
        if (destPath == null) return false;

        if (draggedNode == null || sourceParent == null) return false;

        DefaultMutableTreeNode targetNode =
                (DefaultMutableTreeNode) destPath.getLastPathComponent();
        if (targetNode == null) return false;

        DefaultMutableTreeNode parentForInsert;
        int childIndex = dl.getChildIndex();

        if (childIndex == -1) {
            parentForInsert = (DefaultMutableTreeNode) targetNode.getParent();
            if (parentForInsert == null) return false;
        } else {
            parentForInsert = targetNode;
        }

        if (parentForInsert != sourceParent) return false;

        if (!(parentForInsert instanceof GraffTreeItem parentItem)) return false;
        return parentItem.getGraffNode() instanceof Presentation;
    }

    @Override
    public boolean importData(TransferSupport support) {
        if (!canImport(support)) return false;

        JTree tree = (JTree) support.getComponent();
        DefaultTreeModel model = (DefaultTreeModel) tree.getModel();
        JTree.DropLocation dl = (JTree.DropLocation) support.getDropLocation();
        TreePath destPath = dl.getPath();
        DefaultMutableTreeNode targetNode =
                (DefaultMutableTreeNode) destPath.getLastPathComponent();

        int childIndex = dl.getChildIndex();
        DefaultMutableTreeNode parent;

        if (childIndex == -1) {
            // ako pustis ispod zadnjeg čvora
            parent = (DefaultMutableTreeNode) targetNode.getParent();
            if (parent == null) return false;
            childIndex = parent.getIndex(targetNode) + 1; // ubaci posle njega
        } else {
            parent = targetNode;
        }

        if (parent != sourceParent) return false;

        int oldIndex = sourceParent.getIndex(draggedNode);
        if (oldIndex == -1) return false;

        // ako ide naniže – pomeri index da ne preskoči poziciju
        if (childIndex > oldIndex) childIndex--;

        // osiguraj da je index u validnom opsegu
        int maxIndex = parent.getChildCount();
        if (childIndex < 0) childIndex = 0;
        if (childIndex > maxIndex) childIndex = maxIndex;

        // Ako su ista pozicija – proveri posebne slučajeve za 2 slajda
        if (childIndex == oldIndex) {
            int totalChildren = parent.getChildCount();
            if (totalChildren == 2) {
                // Ako vuces prvi ispod drugog
                if (oldIndex == 0) {
                    childIndex = 1;
                }
                // Ako vuces drugi iznad prvog
                else if (oldIndex == 1) {
                    childIndex = 0;
                }
            } else {
                return false;
            }
        }


        // Premesti cvor
        model.removeNodeFromParent(draggedNode);
        model.insertNodeInto(draggedNode, parent, childIndex);

        // Sinhronizuj model prezentacije
        syncPresentationModel(parent);

        draggedNode = null;
        sourceParent = null;
        return true;
    }

    @Override
    protected void exportDone(JComponent source, Transferable data, int action) {
        draggedNode = null;
        sourceParent = null;
    }

    private void syncPresentationModel(DefaultMutableTreeNode parentNode) {
        if (!(parentNode instanceof GraffTreeItem parentItem)) return;
        if (!(parentItem.getGraffNode() instanceof Presentation presentation)) return;

        List<Slide> newOrder = new ArrayList<>();
        Enumeration<?> children = parentNode.children();
        while (children.hasMoreElements()) {
            Object o = children.nextElement();
            if (o instanceof GraffTreeItem item && item.getGraffNode() instanceof Slide s) {
                newOrder.add(s);
            }
        }
        presentation.getChildren().clear();
        presentation.getChildren().addAll(newOrder);
    }

    private static class NodesTransferable implements Transferable {
        private final DefaultMutableTreeNode node;
        private final DataFlavor flavor;

        public NodesTransferable(DefaultMutableTreeNode node, DataFlavor flavor) {
            this.node = node;
            this.flavor = flavor;
        }

        @Override
        public DataFlavor[] getTransferDataFlavors() {
            return new DataFlavor[]{flavor};
        }

        @Override
        public boolean isDataFlavorSupported(DataFlavor f) {
            return f.equals(flavor);
        }

        @Override
        public Object getTransferData(DataFlavor f)
                throws UnsupportedFlavorException {
            if (!isDataFlavorSupported(f)) throw new UnsupportedFlavorException(f);
            return node;
        }
    }
}
