package com.gabriel.draw.command;

import com.gabriel.drawfx.command.Command;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.AppService;

import javax.script.ScriptEngine;

public class DeleteShapeCommand implements Command {
    private final AppService appService;
    private  final Shape shape;

    public DeleteShapeCommand(AppService appService, Shape shape){
        this.appService = appService;
        this.shape = shape;
    }

    @Override
    public void execute() {
        if (appService == null || shape == null) return;

        appService.delete(shape);
        appService.repaint();
    }

    @Override
    public void undo() {
        if (appService == null || shape == null) return;

        appService.create(shape);
        appService.repaint();

    }

    @Override
    public void redo() {
        if (appService == null || shape == null) return;
        appService.delete(shape);
        appService.repaint();

    }
}
