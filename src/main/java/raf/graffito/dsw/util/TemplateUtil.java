package raf.graffito.dsw.util;

import java.io.File;

public final class TemplateUtil {
    private TemplateUtil() {}

    public static final String TEMPLATE_DIR = "templates";

    public static File ensureTemplateDir() {
        File dir = new File(TEMPLATE_DIR);
        if (!dir.exists()) dir.mkdirs();
        return dir;
    }
}