package raf.graffito.dsw.model.elements;

import com.fasterxml.jackson.annotation.JsonIgnore;
import raf.graffito.dsw.model.SlideElement;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;

public class ImageElement extends SlideElement {

    @JsonIgnore
    private transient BufferedImage image;
    private String imagePath;

    public ImageElement() {
        super(null, 0, 0, 0, 0, false);
    }

    public ImageElement(String name, double x, double y, double width, double height,boolean selected, String imagePath) {
        super(name, x, y, width, height, selected);
        this.imagePath = imagePath;
    }


    public BufferedImage getImage() {
        if (image != null) return image;
        if (imagePath == null || imagePath.isBlank()) return null;

        try {
            File f = new File(imagePath);
            if (f.exists()) {
                image = ImageIO.read(f);
                return image;
            }

            // fallback: ako ipak bude resource putanja "/images/.."
            URL url = getClass().getResource(imagePath);
            if (url != null) {
                image = ImageIO.read(url);
            }
        } catch (Exception ignored) {}

        return image;
    }
    public void setImage(BufferedImage image) { this.image = image; }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public ElementPrototype clone() {
        ImageElement copy = new ImageElement(this.name, this.x, this.y, this.width, this.height,this.selected, this.imagePath);
        copy.rotation = this.rotation;
        return copy;
    }

    @Override
    public String toString() {
        return "Image: " + name;
    }

    @Override
    public boolean contains(double mx, double my) {
        return mx >= x && mx <= x + width &&
                my >= y && my <= y + height;
    }

}