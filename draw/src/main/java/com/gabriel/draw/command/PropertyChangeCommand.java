package com.gabriel.draw.command;

import com.gabriel.drawfx.command.Command;

/**
 * A simple generic command that applies a change and can roll it back.
 * Use this for property-sheet edits. The doAction should apply the new value;
 * the undoAction should restore the old value. Both actions should be idempotent.
 */
public class PropertyChangeCommand implements Command {
    private final Runnable doAction;
    private final Runnable undoAction;

    public PropertyChangeCommand(Runnable doAction, Runnable undoAction) {
        this.doAction = doAction;
        this.undoAction = undoAction;
    }

    @Override
    public void execute() {
        if (doAction != null) doAction.run();
    }

    @Override
    public void undo() {
        if (undoAction != null) undoAction.run();
    }

    @Override
    public void redo() {
        execute();
    }
}
