package raf.graffito.dsw.gui.swing.view.project;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ImageGalleryPanel extends JPanel {

    private final DefaultListModel<String> model = new DefaultListModel<>();
    private final JList<String> list = new JList<>(model);

    public ImageGalleryPanel() {
        setLayout(new BorderLayout());

        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setCellRenderer(new ImagePathCellRenderer());

        JScrollPane scroll = new JScrollPane(list);
        scroll.setPreferredSize(new Dimension(100, 50));

        add(scroll, BorderLayout.CENTER);
        setBorder(BorderFactory.createTitledBorder("Učitane slike"));
    }

    public void setImages(List<String> paths) {
        model.clear();
        if (paths == null) return;
        for (String p : paths) model.addElement(p);
    }

    public JList<String> getList() {
        return list;
    }
}
