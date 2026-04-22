package raf.graffito.dsw.model.elements;

import com.fasterxml.jackson.annotation.JsonIgnore;
import raf.graffito.dsw.model.SlideElement;

import java.awt.*;

public class TextElement extends SlideElement {

    private String text;
    @JsonIgnore
    private Font font;
    @JsonIgnore
    private Color color;

    public TextElement() {
        super(null, 0, 0, 0, 0, false);
        this.text = "";
        this.font = new Font("SansSerif", Font.PLAIN, 16);
        this.color = Color.BLACK;
    }

    public TextElement(String name, String text, double x, double y, double width, double height, boolean selected) {
        super(name, x, y, width, height, selected);
        this.text = text != null ? text : "";
        this.font = new Font("SansSerif", Font.PLAIN, 16);
        this.color = Color.BLACK;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text != null ? text : "";
    }

    public Font getFont() {
        return font;
    }

    public void setFont(Font font) {
        this.font = font;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }


    @Override
    public ElementPrototype clone() {
        TextElement copy = new TextElement(
                this.name,
                this.text,
                this.x, this.y,
                this.width, this.height,
                this.selected
        );
        copy.rotation = this.rotation;
        copy.font = this.font;
        copy.color = this.color;

        return copy;
    }

    @Override
    public boolean contains(double mx, double my) {
        return mx >= x && mx <= x + width &&
                my >= y && my <= y + height;
    }
}
