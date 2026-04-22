package raf.graffito.dsw.util;

import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Project;

public final class TemplateApplier {
    private TemplateApplier() {}

    public static void applyTo(Project target, Project template) {
        if (target == null || template == null) return;

        target.getChildren().clear();

        for (GraffNode child : template.getChildren()) {
            target.add(child);
        }

        target.notifySubscribers(target);
    }
}