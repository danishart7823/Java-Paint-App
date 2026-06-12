/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paintapp;
/**
 *
 * @author 25FA-
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class CanvasPanel extends JPanel implements Drawable {

    public static final Color DEFAULT_BG = Color.WHITE;
    private BufferedImage image;
    private Graphics2D ig;
    private DrawingTool tool;
    private Color bgColor = DEFAULT_BG;
    private int lx, ly;

    public CanvasPanel(int w, int h) {
        setPreferredSize(new Dimension(w, h));
        image = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        ig = image.createGraphics();
        ig.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        clearCanvas();

        MouseAdapter ma = new MouseAdapter() {
            public void mousePressed(MouseEvent e)  { lx = e.getX(); ly = e.getY(); }
            public void mouseDragged(MouseEvent e)  {
                if (tool != null) { tool.draw(ig, lx, ly, e.getX(), e.getY()); repaint(); }
                lx = e.getX(); ly = e.getY();
            }
        };
        addMouseListener(ma);
        addMouseMotionListener(ma);
    }

    @Override
    public void render(Graphics2D g) { g.drawImage(image, 0, 0, null); }

    @Override
    protected void paintComponent(Graphics g) { super.paintComponent(g); render((Graphics2D) g); }

    public void clearCanvas() {
        ig.setColor(bgColor);
        ig.fillRect(0, 0, image.getWidth(), image.getHeight());
        repaint();
    }

    public void setBackgroundColor(Color c) {
        bgColor = c;
        if (tool instanceof EraserTool) ((EraserTool) tool).setBackground(c);
        clearCanvas();
    }

    public void setTool(DrawingTool t) {
        tool = t;
        if (t instanceof EraserTool) ((EraserTool) t).setBackground(bgColor);
    }

    public BufferedImage getImage() { return image; }
    public Color getBgColor() { return bgColor; }
}
