package com.gabriel.draw.view;

import com.gabriel.draw.controller.DrawingController;
import com.gabriel.draw.controller.DrawingWindowController;
import com.gabriel.drawfx.model.Drawing;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;

public class DrawingFrame extends JFrame {


    public DrawingFrame(AppService appService){
        DrawingWindowController drawingWindowController = new DrawingWindowController(appService);
        this.addWindowListener(drawingWindowController);
        this.addWindowFocusListener(drawingWindowController);
        this.addWindowStateListener(drawingWindowController);

        DrawingView drawingView = new DrawingView(appService);

        JToolBar toolBar = new JToolBar();
        JButton lineBtn = new JButton("Line");
        JButton rectBtn = new JButton("Rectangle");
        JButton ellipseBtn = new JButton("Ellipse");

        toolBar.add(lineBtn);
        toolBar.add(rectBtn);
        toolBar.add(ellipseBtn);

        lineBtn.addActionListener(e -> appService.setShapeMode(ShapeMode.Line));
        rectBtn.addActionListener(e -> appService.setShapeMode(ShapeMode.Rectangle));
        ellipseBtn.addActionListener(e -> appService.setShapeMode(ShapeMode.Ellipse));

        this.setLayout(new BorderLayout());
        this.add(toolBar, BorderLayout.NORTH);
        this.add(drawingView, BorderLayout.CENTER);

    }
}
