/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paintapp;
/**
 *
 * @author 25FA-
 */

import java.awt.*;

public abstract class DrawingTool {
    private Color color;
    private int size;
    private String name;

    public DrawingTool(String name, Color color, int size) {
        this.name = name;
        this.color = color;
        this.size = size;
    }

    public abstract void draw(Graphics2D g, int x1, int y1, int x2, int y2);

    protected void applySettings(Graphics2D g) {
        g.setColor(color);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setStroke(new BasicStroke(size, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
    }

    public Color getColor() { return color; }
    public void setColor(Color c) { this.color = c; }
    public int getSize() { return size; }
    public void setSize(int s) { this.size = s; }
    public String getName() { return name; }
}
