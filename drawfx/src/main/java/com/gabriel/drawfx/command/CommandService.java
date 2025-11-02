package com.gabriel.drawfx.command;

import java.util.Stack;
public class CommandService {
    static Stack<Command> undoStack = new Stack<Command>();
    static Stack<Command> redoStack = new Stack<Command>();

    /**
     * Execute an undoable command - adds to undo stack
     * Use for: creating/deleting shapes, moving/scaling shapes, changing shape properties
     */
    public static void ExecuteCommand(Command command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear(); // Clear redo stack when new command is executed
    }

    /**
     * Execute a non-undoable command - does NOT add to undo stack
     * Use for: selecting shapes, setting draw mode, setting fill color for new shapes
     */
    public static void ExecuteNonUndoableCommand(Command command) {
        command.execute();
    }

    public static void undo() {
        if (undoStack.empty())
            return;
        Command command = undoStack.pop();
        command.undo();
        redoStack.push(command);
    }

    public static void redo() {
        if (redoStack.empty())
            return;
        Command command = redoStack.pop();
        command.execute();
        undoStack.push(command);
    }

    public static boolean canUndo() {
        return !undoStack.empty();
    }

    public static boolean canRedo() {
        return !redoStack.empty();
    }

    public static void clearHistory() {
        undoStack.clear();
        redoStack.clear();
    }
}
