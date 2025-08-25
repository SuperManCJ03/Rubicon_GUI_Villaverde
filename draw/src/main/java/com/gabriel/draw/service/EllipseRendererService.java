package com.gabriel.draw.service;

import com.gabriel.draw.model.Ellipse;
import com.gabriel.drawfx.service.RendererService;
import com.gabriel.drawfx.model.Shape;
import java.awt.*;
import java.lang.Math.*;

public class EllipseRendererService implements RendererService{

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        int startX, startY, width, height;
        Ellipse ellipse = (Ellipse) shape;

        startX = Math.min(ellipse.getLocation().x, ellipse.getEnd().x);
        startY = Math.min(ellipse.getLocation().y, ellipse.getEnd().y);
        width = Math.abs(ellipse.getLocation().x - ellipse.getEnd().x);
        height = Math.abs(ellipse.getLocation().y - ellipse.getEnd().y);

        //  g.setColor(shape.getColor());
        //g.setXORMode(shape.getColor());
        if (xor) {
            g.setXORMode(Color.WHITE);
        } else {
            g.setPaintMode();
            g.setColor(shape.getColor());
        }
        g.drawOval(startX, startY, width, height);
    }
}
