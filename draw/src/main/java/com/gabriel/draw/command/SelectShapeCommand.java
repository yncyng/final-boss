package com.gabriel.draw.command;

import com.gabriel.drawfx.command.Command;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.AppService;

import java.util.Collection;

public class SelectShapeCommand implements Command {
    private final AppService appService;
    private final Collection<Shape> targets;

    public SelectShapeCommand(AppService appService, Collection<Shape> targets) {
        this.appService = appService;
        this.targets = targets;
    }

    @Override
    public void execute() {
        if (appService != null)
            appService.repaint();

    }

    @Override
    public void undo() {
        if (appService != null)
            appService.repaint();

    }

    @Override
    public void redo() {
        execute();

    }
}
