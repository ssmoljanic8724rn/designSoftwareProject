package raf.graffito.dsw.controller;

public class ActionManager {
    AboutUs aboutUs;
    ExitAction exitAction;
    private NewProjectAction newProjectAction;
    DeleteAction deleteAction;
    ChangeProjectTitleAction changeProjectTitleAction;
    ChangeProjectAuthorAction changeProjectAuthorAction;
    MoveStateAction moveStateAction;
    ResizeStateAction resizeStateAction;
    SelectStateAction selectStateAction;
    ZoomStateAction zoomStateAction;
    AddImageStateAction addImageStateAction;
    AddLogoStateAction addLogoStateAction;
    AddTextStateAction addTextStateAction;
    RotateLeftAction rotateLeftAction;
    RotateRightAction rotateRightAction;
    CopyElementAction copyElementAction;
    DeleteElementAction deleteElementAction;
    UndoAction undoAction;
    RedoAction redoAction;
    OpenAction openAction;
    SaveAction saveAction;
    SaveAsAction saveAsAction;
    LoadTemplateAction loadTemplateAction;
    SaveTemplateAction saveTemplateAction;
    LoadImageAction loadImageAction;
    NormalModeAction normalModeAction;
    FullscreenModeAction fullscreenModeAction;
    SmallModeAction smallModeAction;



    public ActionManager() {
        aboutUs = new AboutUs();
        exitAction = new ExitAction();
        newProjectAction = new NewProjectAction();
        deleteAction = new DeleteAction();
        changeProjectTitleAction = new ChangeProjectTitleAction();
        changeProjectAuthorAction = new ChangeProjectAuthorAction();
        moveStateAction = new MoveStateAction();
        resizeStateAction = new ResizeStateAction();
        selectStateAction = new SelectStateAction();
        zoomStateAction = new ZoomStateAction();
        addImageStateAction = new AddImageStateAction();
        addTextStateAction = new AddTextStateAction();
        addLogoStateAction = new AddLogoStateAction();
        rotateLeftAction = new RotateLeftAction();
        rotateRightAction = new RotateRightAction();
        copyElementAction = new CopyElementAction();
        deleteElementAction = new DeleteElementAction();
        undoAction = new UndoAction();
        redoAction = new RedoAction();
        openAction = new OpenAction();
        saveAction = new SaveAction();
        saveAsAction = new SaveAsAction();
        loadTemplateAction = new LoadTemplateAction();
        saveTemplateAction = new SaveTemplateAction();
        loadImageAction = new LoadImageAction();
        normalModeAction = new NormalModeAction();
        fullscreenModeAction = new FullscreenModeAction();
        smallModeAction = new SmallModeAction();
    }

    public AboutUs getAboutUs() {
        return aboutUs;
    }

    public void setAboutUs(AboutUs aboutUs) {
        this.aboutUs = aboutUs;
    }

    public ExitAction getExitAction() {
        return exitAction;
    }

    public void setExitAction(ExitAction exitAction) {
        this.exitAction = exitAction;
    }

    public NewProjectAction getNewProjectAction() {
        return newProjectAction;
    }

    public void setNewProjectAction(NewProjectAction newProjectAction) {
        this.newProjectAction = newProjectAction;
    }

    public DeleteAction getDeleteAction() {
        return deleteAction;
    }

    public void setDeleteAction(DeleteAction deleteAction) {
        this.deleteAction = deleteAction;
    }

    public ChangeProjectTitleAction getChangeProjectTitleAction() {
        return changeProjectTitleAction;
    }

    public void setChangeProjectTitleAction(ChangeProjectTitleAction changeProjectTitleAction) {
        this.changeProjectTitleAction = changeProjectTitleAction;
    }

    public ChangeProjectAuthorAction getChangeProjectAuthorAction() {
        return changeProjectAuthorAction;
    }

    public void setChangeProjectAuthorAction(ChangeProjectAuthorAction changeProjectAuthorAction) {
        this.changeProjectAuthorAction = changeProjectAuthorAction;
    }

    public MoveStateAction getMoveStateAction() {
        return moveStateAction;
    }

    public void setMoveStateAction(MoveStateAction moveStateAction) {
        this.moveStateAction = moveStateAction;
    }

    public ResizeStateAction getResizeStateAction() {
        return resizeStateAction;
    }

    public void setResizeStateAction(ResizeStateAction resizeStateAction) {
        this.resizeStateAction = resizeStateAction;
    }


    public SelectStateAction getSelectStateAction() {
        return selectStateAction;
    }

    public void setSelectStateAction(SelectStateAction selectStateAction) {
        this.selectStateAction = selectStateAction;
    }

    public ZoomStateAction getZoomStateAction() {
        return zoomStateAction;
    }

    public void setZoomStateAction(ZoomStateAction zoomStateAction) {
        this.zoomStateAction = zoomStateAction;
    }

    public AddImageStateAction getAddImageStateAction() {
        return addImageStateAction;
    }

    public void setAddImageStateAction(AddImageStateAction addImageStateAction) {
        this.addImageStateAction = addImageStateAction;
    }

    public AddLogoStateAction getAddLogoStateAction() {
        return addLogoStateAction;
    }

    public void setAddLogoStateAction(AddLogoStateAction addLogoStateAction) {
        this.addLogoStateAction = addLogoStateAction;
    }

    public AddTextStateAction getAddTextStateAction() {
        return addTextStateAction;
    }

    public void setAddTextStateAction(AddTextStateAction addTextStateAction) {
        this.addTextStateAction = addTextStateAction;
    }

    public RotateLeftAction getRotateLeftAction() {
        return rotateLeftAction;
    }

    public void setRotateLeftAction(RotateLeftAction rotateLeftAction) {
        this.rotateLeftAction = rotateLeftAction;
    }

    public RotateRightAction getRotateRightAction() {
        return rotateRightAction;
    }

    public void setRotateRightAction(RotateRightAction rotateRightAction) {
        this.rotateRightAction = rotateRightAction;
    }

    public CopyElementAction getCopyElementAction() {
        return copyElementAction;
    }

    public void setCopyElementAction(CopyElementAction copyElementAction) {
        this.copyElementAction = copyElementAction;
    }

    public DeleteElementAction getDeleteElementAction() {
        return deleteElementAction;
    }

    public void setDeleteElementAction(DeleteElementAction deleteElementAction) {
        this.deleteElementAction = deleteElementAction;
    }

    public RedoAction getRedoAction() {
        return redoAction;
    }

    public void setRedoAction(RedoAction redoAction) {
        this.redoAction = redoAction;
    }

    public UndoAction getUndoAction() {
        return undoAction;
    }

    public void setUndoAction(UndoAction undoAction) {
        this.undoAction = undoAction;
    }

    public OpenAction getOpenAction() {
        return openAction;
    }

    public void setOpenAction(OpenAction openAction) {
        this.openAction = openAction;
    }

    public SaveAction getSaveAction() {
        return saveAction;
    }

    public void setSaveAction(SaveAction saveAction) {
        this.saveAction = saveAction;
    }

    public SaveAsAction getSaveAsAction() {
        return saveAsAction;
    }

    public void setSaveAsAction(SaveAsAction saveAsAction) {
        this.saveAsAction = saveAsAction;
    }

    public LoadTemplateAction getLoadTemplateAction() {
        return loadTemplateAction;
    }

    public void setLoadTemplateAction(LoadTemplateAction loadTemplateAction) {
        this.loadTemplateAction = loadTemplateAction;
    }

    public SaveTemplateAction getSaveTemplateAction() {
        return saveTemplateAction;
    }

    public void setSaveTemplateAction(SaveTemplateAction saveTemplateAction) {
        this.saveTemplateAction = saveTemplateAction;
    }

    public LoadImageAction getLoadImageAction() {
        return loadImageAction;
    }

    public void setLoadImageAction(LoadImageAction loadImageAction) {
        this.loadImageAction = loadImageAction;
    }

    public FullscreenModeAction getFullscreenModeAction() {
        return fullscreenModeAction;
    }

    public void setFullscreenModeAction(FullscreenModeAction fullscreenModeAction) {
        this.fullscreenModeAction = fullscreenModeAction;
    }

    public NormalModeAction getNormalModeAction() {
        return normalModeAction;
    }

    public void setNormalModeAction(NormalModeAction normalModeAction) {
        this.normalModeAction = normalModeAction;
    }

    public SmallModeAction getSmallModeAction() {
        return smallModeAction;
    }

    public void setSmallModeAction(SmallModeAction smallModeAction) {
        this.smallModeAction = smallModeAction;
    }
}