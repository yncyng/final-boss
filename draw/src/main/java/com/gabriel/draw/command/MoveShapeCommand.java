package com.gabriel.draw.command;

import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.drawfx.command.Command;

import java.awt.*;

public class MoveShapeCommand implements Command{
    private final AppService appService;
    private final Shape shape;
    private final Point newLoc;
    private Point oldLoc;

    public MoveShapeCommand(AppService appService, Shape shape, Point newLoc, Point oldLoc) {
        this.appService = appService;
        this.newLoc = newLoc;
        this.oldLoc = oldLoc;
        this.shape = shape;
    }

    @Override
    public void execute() {
        if (appService == null || shape == null || newLoc == null) return;
        if (oldLoc == null) {
            oldLoc = shape.getLocation();
        }
        appService.move(shape, oldLoc, newLoc);
    }

    @Override
    public void undo() {
        if (appService == null || shape == null || newLoc == null || oldLoc == null) return;
        appService.move(shape, newLoc, oldLoc);
    }

    @Override
    public void redo() {
        execute();
    }
}


