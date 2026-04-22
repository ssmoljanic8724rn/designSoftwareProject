package raf.graffito.dsw.gui.swing.tree.view;

import raf.graffito.dsw.gui.swing.tree.model.GraffTreeItem;
import raf.graffito.dsw.model.*;
import raf.graffito.dsw.model.elements.ImageElement;
import raf.graffito.dsw.model.elements.LogoElement;
import raf.graffito.dsw.model.elements.TextElement;

import javax.swing.*;
import javax.swing.tree.DefaultTreeCellRenderer;
import java.awt.*;
import java.net.URL;

public class GraffTreeCellRenderer extends DefaultTreeCellRenderer {
    public GraffTreeCellRenderer() {
    }

    public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus) {

        super.getTreeCellRendererComponent(tree, value, sel,expanded, leaf, row, hasFocus);
        URL imageURL = null;

        if (((GraffTreeItem)value).getGraffNode() instanceof Workspace) {
            imageURL = getClass().getResource("/images/icons8-folder-30.png");
        }
        else if (((GraffTreeItem)value).getGraffNode() instanceof Project) {
            imageURL = getClass().getResource("/images/icons8-project-28.png");
        }
        else if (((GraffTreeItem)value).getGraffNode() instanceof Presentation) {
            imageURL = getClass().getResource("/images/icons8-file-powerpoint-25.png");
        }
        else if (((GraffTreeItem)value).getGraffNode() instanceof Slide) {
            imageURL = getClass().getResource("/images/icons8-slide-20.png");
        }
         else if (((GraffTreeItem)value).getGraffNode() instanceof ImageElement) {
            imageURL = getClass().getResource("/images/icons8-image-20.png");
        }
         else if (((GraffTreeItem)value).getGraffNode() instanceof TextElement) {
            imageURL = getClass().getResource("/images/icons8-text-20.png");
        }
         else if (((GraffTreeItem)value).getGraffNode() instanceof LogoElement) {
            imageURL = getClass().getResource("/images/icons8-b-20.png");
        }


        Icon icon = null;
        if (imageURL != null)
            icon = new ImageIcon(imageURL);
        setIcon(icon);

        return this;
    }

}
