package raf.graffito.dsw.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import raf.graffito.dsw.model.elements.ElementPrototype;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import raf.graffito.dsw.model.elements.ImageElement;
import raf.graffito.dsw.model.elements.LogoElement;
import raf.graffito.dsw.model.elements.TextElement;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "elementType"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = TextElement.class, name = "text"),
        @JsonSubTypes.Type(value = ImageElement.class, name = "image"),
        @JsonSubTypes.Type(value = LogoElement.class, name = "logo")
})

public abstract class SlideElement extends GraffLeaf implements ElementPrototype {

    protected double x;
    protected double y;
    protected double width;
    protected double height;
    protected double rotation;
    @JsonIgnore
    protected boolean selected;

    protected SlideElement() {
        super(null);
    }


    public SlideElement(String name, double x, double y, double width, double height, boolean selected) {
        super(name);
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.selected = selected;
        this.rotation = 0.0;
    }


    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getRotation() {
        return rotation;
    }

    public void setRotation(double rotation) {
        this.rotation = rotation;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    @Override
    public abstract ElementPrototype clone();

    public abstract boolean contains(double mx, double my);
}
