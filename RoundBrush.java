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

public class RoundBrush extends DrawingTool {
    public RoundBrush(Color color, int size) { super("Round Brush", color, size); }

    @Override
    public void draw(Graphics2D g, int x1, int y1, int x2, int y2) {
        applySettings(g);
        g.drawLine(x1, y1, x2, y2);
    }
}

