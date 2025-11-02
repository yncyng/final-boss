package com.gabriel.draw.command;

import com.gabriel.drawfx.command.Command;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.AppService;

import java.awt.*;

public class ScaleShapeCommand implements Command {
    private final AppService appService;
    private final Shape shape;
    private final Point newLoc;
    private final Point newEnd;
    private final Point oldLoc;
    private final Point oldEnd;

    public ScaleShapeCommand(AppService appService, Shape shape, Point newLoc, Point newEnd, Point oldLoc, Point oldEnd) {
        this.appService = appService;
        this.shape = shape;
        this.newLoc = newLoc;
        this.newEnd = newEnd;
        this.oldLoc = oldLoc;
        this.oldEnd = oldEnd;
    }

    @Override
    public void execute() {
        if (appService == null || shape == null || newEnd == null || newLoc == null) return;
        // Move using known old and new locations
        appService.move(shape, oldLoc, newLoc);
        // Scale using convenience overload that takes end point only
        appService.scale(shape, newEnd);
    }

    @Override
    public void undo() {
        if (appService == null || shape == null || oldEnd == null || oldLoc == null) return;
        appService.move(shape, newLoc, oldLoc);
        appService.scale(shape, oldEnd);
    }

    @Override
    public void redo() {
        execute();
    }
}
