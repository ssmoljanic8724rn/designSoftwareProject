package raf.graffito.dsw.gui.swing.tree.view;

import raf.graffito.dsw.gui.swing.tree.controller.GraffTreeCellEditor;
import raf.graffito.dsw.gui.swing.tree.controller.GraffTreeMouseListener;
import raf.graffito.dsw.gui.swing.tree.controller.GraffTreeSelectionListener;
import raf.graffito.dsw.message.Subscriber;

import javax.swing.*;
import javax.swing.tree.DefaultTreeModel;

public class GraffTreeView extends JTree  implements Subscriber {
    public GraffTreeView(DefaultTreeModel defaultTreeModel) {
        setModel(defaultTreeModel);  // Setujemo model
        GraffTreeCellRenderer ruTreeCellRenderer = new GraffTreeCellRenderer(); // Kreiramo renderer
        addTreeSelectionListener(new GraffTreeSelectionListener()); // Dodajemo listener za selekciju
        addMouseListener(new GraffTreeMouseListener(this));
        setCellEditor(new GraffTreeCellEditor(this, ruTreeCellRenderer));
        setCellRenderer(ruTreeCellRenderer); // Postavljamo renderer
        setEditable(true);

        // === Drag & Drop setup ===
        setDragEnabled(true);
        setDropMode(DropMode.ON_OR_INSERT);
        setTransferHandler(new raf.graffito.dsw.gui.swing.tree.controller.GraffTransferHandler());

    }

    @Override
    public void update(Object object) {
        SwingUtilities.invokeLater(() -> {
            ((DefaultTreeModel) getModel()).reload();
        });
    }
}
