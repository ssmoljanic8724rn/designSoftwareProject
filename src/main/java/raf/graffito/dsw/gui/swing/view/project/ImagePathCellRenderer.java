package raf.graffito.dsw.gui.swing.view.project;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class ImagePathCellRenderer extends DefaultListCellRenderer {

    private final Map<String, ImageIcon> cache = new HashMap<>();
    private static final int THUMB_W = 50;
    private static final int THUMB_H = 50;

    @Override
    public Component getListCellRendererComponent(
            JList<?> list, Object value, int index,
            boolean isSelected, boolean cellHasFocus
    ) {
        JLabel lbl = (JLabel) super.getListCellRendererComponent(
                list, value, index, isSelected, cellHasFocus
        );

        String path = (String) value;

        lbl.setText("");
        lbl.setIcon(getThumb(path));
        lbl.setHorizontalAlignment(SwingConstants.CENTER);
        lbl.setHorizontalTextPosition(SwingConstants.CENTER);
        lbl.setVerticalTextPosition(SwingConstants.BOTTOM);
        lbl.setIconTextGap(6);
        lbl.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        return lbl;
    }

    private ImageIcon getThumb(String path) {
        if (path == null) return null;
        if (cache.containsKey(path)) return cache.get(path);

        try {
            BufferedImage img = ImageIO.read(new File(path));
            if (img == null) return null;

            Image scaled = img.getScaledInstance(THUMB_W, THUMB_H, Image.SCALE_DEFAULT);
            ImageIcon icon = new ImageIcon(scaled);
            cache.put(path, icon);
            return icon;
        } catch (Exception e) {
            return null;
        }
    }
}
