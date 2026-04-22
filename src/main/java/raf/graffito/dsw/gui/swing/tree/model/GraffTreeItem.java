package raf.graffito.dsw.gui.swing.tree.model;

import raf.graffito.dsw.model.GraffNode;

import javax.swing.tree.DefaultMutableTreeNode;
import java.lang.classfile.components.ClassPrinter;

public class GraffTreeItem extends DefaultMutableTreeNode {
    private GraffNode graffNode;
    public GraffTreeItem(GraffNode graffNode) {
        this.graffNode = graffNode;
    }
    public String toString() {
        if (graffNode == null) {
            return "(null)";
        }
        String name = graffNode.getName();

        if(name == null || name.isEmpty()){
            return "Unnamed";
        }
            return name;

    }
    public void setName(String name) {
        this.graffNode.setName(name);
    }

    public GraffNode getGraffNode() {
        return graffNode;
    }

    public void setGraffNode(GraffNode graffNode) {
        this.graffNode = graffNode;
    }
}
