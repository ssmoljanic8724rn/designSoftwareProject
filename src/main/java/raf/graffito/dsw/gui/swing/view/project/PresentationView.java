package raf.graffito.dsw.gui.swing.view.project;
import raf.graffito.dsw.controller.SlideMouseListener;
import raf.graffito.dsw.core.ApplicationFramework;
import raf.graffito.dsw.gui.swing.state.StateManager;
import raf.graffito.dsw.message.Subscriber;
import raf.graffito.dsw.model.GraffNode;
import raf.graffito.dsw.model.Presentation;
import raf.graffito.dsw.model.Slide;

import javax.swing.*;
import java.awt.*;

public class PresentationView extends JPanel implements Subscriber {

    private final Presentation presentation;
    private JLabel titleLabel;
    private SlideView slideView;

    public PresentationView(Presentation presentation) {
        this.presentation = presentation;
        this.presentation.addSubscriber(this);
        initialise();
    }

    private void initialise() {
        setLayout(new BorderLayout());


        titleLabel = new JLabel("Prezentacija: " + presentation.getName(), SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(titleLabel, BorderLayout.NORTH);

        Slide initialSlide = findFirstSlide();

        slideView = new SlideView(initialSlide);
        add(slideView, BorderLayout.CENTER);

        ApplicationFramework.getInstance()
                .getWindowModeManager()
                .setActiveSlideView(slideView);


        StateManager stateManager = ApplicationFramework
                .getInstance()
                .getStateManager();

        SlideMouseListener sml = new SlideMouseListener(slideView, stateManager);
        slideView.addMouseListener(sml);
        slideView.addMouseMotionListener(sml);
        slideView.addMouseWheelListener(sml);

    }


    private Slide findFirstSlide() {
        for (GraffNode child : presentation.getChildren()) {
            if (child instanceof Slide s) {
                return s;
            }
        }
        return null;
    }

    public Presentation getPresentation() {
        return presentation;
    }


    public  SlideView getSlideView() {
        return slideView;
    }


    public void showSlide(Slide slide) {
        if (slideView != null) {
            slideView.setSlide(slide);
        }
    }


    @Override
    public void update(Object object) {

        if (object instanceof Presentation p && p == presentation) {

            titleLabel.setText("Prezentacija: " + presentation.getName());

            if (slideView.getSlide() == null) {
                Slide first = findFirstSlide();
                if (first != null) {
                    slideView.setSlide(first);
                }
            }

            revalidate();
            repaint();
        }
    }
}
