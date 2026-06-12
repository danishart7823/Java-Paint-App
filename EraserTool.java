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

public class EraserTool extends DrawingTool {
    public EraserTool(int size) { super("Eraser", Color.WHITE, size); }

    public void setBackground(Color bg) {setColor(bg);}

    @Override
    public void draw(Graphics2D g, int x1, int y1, int x2, int y2) {
        g.setColor(getColor());
        int s = getSize() * 2;
        g.fillRect(x2 - s / 2, y2 - s / 2, s, s);
    }
}
