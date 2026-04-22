package raf.graffito.dsw.core;

import raf.graffito.dsw.gui.swing.state.StateManager;
import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.gui.swing.view.WindowModeManager;
import raf.graffito.dsw.logger.Logger;
import raf.graffito.dsw.logger.LoggerFactory;
import raf.graffito.dsw.message.MessageGenerator;
import raf.graffito.dsw.model.GraffRepository;
import raf.graffito.dsw.model.GraffRepositoryImpl;
import raf.graffito.dsw.model.space.PixelMatrixSpaceCheckStrategy;
import raf.graffito.dsw.model.space.SlideSpaceService;

public class ApplicationFramework {

    private static ApplicationFramework instance;

    private  LoggerFactory loggerFactory;

    protected Gui gui;
    protected GraffRepository graffRepository;
    private StateManager stateManager;
    private SlideSpaceService slideSpaceService;
    private WindowModeManager windowModeManager;

    private ApplicationFramework(){
        initialize(gui,graffRepository);
    }

    public static ApplicationFramework getInstance(){
        if(instance == null){
            instance = new ApplicationFramework();
        }
        return instance;
    }

    public void initialize(Gui gui, GraffRepository graffRepository){

        this.loggerFactory = new LoggerFactory();
        this.gui = gui;
        this.graffRepository = new GraffRepositoryImpl();
        this.stateManager = new StateManager();
        this.slideSpaceService = new SlideSpaceService();

        MessageGenerator generator = MessageGenerator.getInstance();


        Logger consoleLogger = LoggerFactory.createLogger("console");
        Logger fileLogger = LoggerFactory.createLogger("file");


        generator.addSubscriber(consoleLogger);
        generator.addSubscriber(fileLogger);


        MainFrame mainFrame = MainFrame.getInstance();
        mainFrame.setVisible(true);

        this.windowModeManager = new WindowModeManager(MainFrame.getInstance());



        //getSlideSpaceService().setStrategy(new PixelMatrixSpaceCheckStrategy());

    }

    public Gui getGui() {
        return gui;
    }

    public void setGui(Gui gui) {
        this.gui = gui;
    }

    public GraffRepository getGraffRepository() {
        return graffRepository;
    }

    public void setGraffRepository(GraffRepository graffRepository) {
        this.graffRepository = graffRepository;
    }

    public StateManager getStateManager() {
        return stateManager;
    }

    public void setStateManager(StateManager stateManager) {
        this.stateManager = stateManager;
    }

    public static void setInstance(ApplicationFramework instance) {
        ApplicationFramework.instance = instance;
    }

    public LoggerFactory getLoggerFactory() {
        return loggerFactory;
    }

    public void setLoggerFactory(LoggerFactory loggerFactory) {
        this.loggerFactory = loggerFactory;
    }

    public SlideSpaceService getSlideSpaceService() {
        return slideSpaceService;
    }

    public void setSlideSpaceService(SlideSpaceService slideSpaceService) {
        this.slideSpaceService = slideSpaceService;
    }

    public WindowModeManager getWindowModeManager() {
        return windowModeManager;
    }
}
