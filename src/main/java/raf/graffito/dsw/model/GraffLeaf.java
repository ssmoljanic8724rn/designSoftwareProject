package raf.graffito.dsw.model;

import java.util.Collections;
import java.util.List;

public abstract class GraffLeaf extends GraffNode {

    public GraffLeaf() {
        super(null);
    }

    public GraffLeaf(String name) {
        super(name);
    }

    @Override
    public GraffNode findByName(String name) {
        if (this.name.equals(name)) {
            return this;
        }
        return null;
    }


}
