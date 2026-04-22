package raf.graffito.dsw.gui.swing.command;

import raf.graffito.dsw.gui.swing.view.MainFrame;
import raf.graffito.dsw.model.Project;

import java.util.Stack;

public class CommandManager {

    private final Stack<Command> undoStack = new Stack<>();
    private final Stack<Command> redoStack = new Stack<>();

    public void pushAndExecute(Command command) {
        if (command == null) return;

        command.execute();
        undoStack.push(command);
        redoStack.clear();

        Project project = MainFrame.getInstance().getProjectView().getCurrentProject();
        if (project != null) {
            project.markDirty();
        }
    }

    public boolean canUndo() {

        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    public void undo() {
        if (undoStack.isEmpty()) return;
        Command c = undoStack.pop();
        c.undo();
        redoStack.push(c);
    }

    public void redo() {
        if (redoStack.isEmpty()) return;
        Command c = redoStack.pop();
        c.execute();
        undoStack.push(c);
    }

    public void clear() {
        undoStack.clear();
        redoStack.clear();
    }
}
