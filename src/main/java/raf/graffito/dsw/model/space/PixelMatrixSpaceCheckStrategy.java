package raf.graffito.dsw.model.space;

import raf.graffito.dsw.model.Slide;
import raf.graffito.dsw.model.SlideElement;

import java.util.List;

public class PixelMatrixSpaceCheckStrategy implements SpaceCheckStrategy {

    private final int gridW;
    private final int gridH;

    public PixelMatrixSpaceCheckStrategy() {
        this(400, 225);
    }

    public PixelMatrixSpaceCheckStrategy(int gridW, int gridH) {
        this.gridW = Math.max(10, gridW);
        this.gridH = Math.max(10, gridH);
    }

    @Override
    public boolean hasEnoughSpace(Slide slide, SlideElement newElement, double slideWidth, double slideHeight) {
        if (slide == null || newElement == null) return false;

        double total = slideWidth * slideHeight;
        if (total <= 0) return false;

        boolean[][] occ = new boolean[gridH][gridW];

        fill(occ, slide.getElements(), slideWidth, slideHeight);
        fillOne(occ, newElement, slideWidth, slideHeight);

        int occupiedCells = 0;
        int allCells = gridW * gridH;
        for (int r = 0; r < gridH; r++) {
            for (int c = 0; c < gridW; c++) {
                if (occ[r][c]) occupiedCells++;
            }
        }

        double occupiedRatio = occupiedCells / (double) allCells;
        double freeRatio = 1.0 - occupiedRatio;

        return freeRatio >= SpaceRules.MIN_FREE_RATIO;
    }

    private void fill(boolean[][] occ, List<SlideElement> elements, double slideW, double slideH) {
        for (SlideElement el : elements) {
            fillOne(occ, el, slideW, slideH);
        }
    }

    private void fillOne(boolean[][] occ, SlideElement el, double slideW, double slideH) {

        double ex1 = el.getX();
        double ey1 = el.getY();
        double ex2 = el.getX() + el.getWidth();
        double ey2 = el.getY() + el.getHeight();

        ex1 = clamp(ex1, 0, slideW);
        ex2 = clamp(ex2, 0, slideW);
        ey1 = clamp(ey1, 0, slideH);
        ey2 = clamp(ey2, 0, slideH);

        if (ex2 <= ex1 || ey2 <= ey1) return;

        int c1 = (int) Math.floor((ex1 / slideW) * gridW);
        int c2 = (int) Math.ceil((ex2 / slideW) * gridW) - 1;
        int r1 = (int) Math.floor((ey1 / slideH) * gridH);
        int r2 = (int) Math.ceil((ey2 / slideH) * gridH) - 1;

        c1 = clampInt(c1, 0, gridW - 1);
        c2 = clampInt(c2, 0, gridW - 1);
        r1 = clampInt(r1, 0, gridH - 1);
        r2 = clampInt(r2, 0, gridH - 1);

        for (int r = r1; r <= r2; r++) {
            for (int c = c1; c <= c2; c++) {
                occ[r][c] = true;
            }
        }
    }

    private static double clamp(double v, double lo, double hi) {
        return Math.max(lo, Math.min(hi, v));
    }

    private static int clampInt(int v, int lo, int hi) {
        return Math.max(lo, Math.min(hi, v));
    }
}
