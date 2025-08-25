package com.gabriel.draw.service;

import com.gabriel.draw.model.Rectangle;
import com.gabriel.drawfx.service.RendererService;
import com.gabriel.drawfx.model.Shape;
import java.awt.*;
import java.lang.Math.*;

public class RectangleRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        int startX, startY, width, height;
        Rectangle rectangle = (Rectangle) shape;

        startX = Math.min(rectangle.getLocation().x, rectangle.getEnd().x);
        startY = Math.min(rectangle.getLocation().y, rectangle.getEnd().y);
        width = Math.abs(rectangle.getLocation().x - rectangle.getEnd().x);
        height = Math.abs(rectangle.getLocation().y - rectangle.getEnd().y);

        //  g.setColor(shape.getColor());
        //g.setXORMode(shape.getColor());
        if (xor) {
            g.setXORMode(Color.WHITE);
        } else {
            g.setPaintMode();
            g.setColor(shape.getColor());
        }
        g.drawRect(startX, startY, width, height);
    }
}
