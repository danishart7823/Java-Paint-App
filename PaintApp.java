/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.paintapp;

/**
 *
 * @author 25FA-
 */

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class PaintApp extends JFrame {

    private CanvasPanel canvas;
    private DrawingTool roundBrush, eraser, currentTool;
    private Color currentColor = Color.BLACK;
    private int currentSize = 5;
    private JLabel colorPreview;

    private static final Color[] PALETTE = {
        Color.BLACK,        new Color(239, 68, 68),
        new Color(249,115,22), new Color(234,179,8),
        new Color(34,197,94),  new Color(6,182,212),
        new Color(99,102,241), new Color(168,85,247),
        new Color(236,72,153), Color.WHITE,
        new Color(156,163,175),new Color(100,116,139)
    };

    public PaintApp() {
        roundBrush  = new RoundBrush(currentColor, currentSize);
        eraser      = new EraserTool(currentSize);
        currentTool = roundBrush;

        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception e) { System.err.println(e.getMessage()); }

        setTitle("JavaPaint — OOP Project");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(buildTopBar(),  BorderLayout.NORTH);
        add(buildSidebar(), BorderLayout.WEST);
        add(buildCanvas(),  BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ── TOP BAR ──────────────────────────────────────────────────────────
    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new Color(30, 41, 59));
        bar.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        JLabel title = new JLabel("🎨 JavaPaint");
        title.setFont(new Font("Segoe UI", Font.BOLD, 17));
        title.setForeground(Color.WHITE);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btns.setOpaque(false);
        btns.add(actionBtn("🗑 Clear", new Color(239,68,68),  e -> {
            if (JOptionPane.showConfirmDialog(this, "Clear canvas?", "Confirm",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) canvas.clearCanvas();
        }));
        btns.add(actionBtn("💾 Save", new Color(34,197,94), e -> saveImage()));

        bar.add(title, BorderLayout.WEST);
        bar.add(btns,  BorderLayout.EAST);
        return bar;
    }

    // ── SIDEBAR ──────────────────────────────────────────────────────────
    private JPanel buildSidebar() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(new Color(248, 250, 252));
        p.setBorder(BorderFactory.createEmptyBorder(14, 10, 14, 10));
        p.setPreferredSize(new Dimension(200, 500));

        // Tools
        p.add(label("TOOLS"));
        p.add(Box.createVerticalStrut(6));
        JPanel tools = new JPanel(new GridLayout(1, 2, 6, 0));
        tools.setOpaque(false);
        tools.setMaximumSize(new Dimension(200, 40));
        ButtonGroup bg = new ButtonGroup();

        JToggleButton rb = toolBtn("● Brush");
        JToggleButton eb = toolBtn("◻ Eraser");
        bg.add(rb); bg.add(eb);
        rb.setSelected(true);
        rb.addActionListener(e -> setTool(roundBrush));
        eb.addActionListener(e -> setTool(eraser));
        tools.add(rb); tools.add(eb);
        p.add(tools);

        // Size
        p.add(Box.createVerticalStrut(16));
        p.add(label("BRUSH SIZE"));
        p.add(Box.createVerticalStrut(6));
        JLabel sizeVal = new JLabel("Size: " + currentSize, SwingConstants.CENTER);
        sizeVal.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        sizeVal.setForeground(new Color(100,116,139));
        sizeVal.setAlignmentX(CENTER_ALIGNMENT);
        JSlider slider = new JSlider(1, 40, currentSize);
        slider.setOpaque(false);
        slider.setMaximumSize(new Dimension(140, 28));
        slider.setAlignmentX(CENTER_ALIGNMENT);
        slider.addChangeListener(e -> {
            currentSize = slider.getValue();
            sizeVal.setText("Size: " + currentSize);
            roundBrush.setSize(currentSize);
            eraser.setSize(currentSize);
            currentTool.setSize(currentSize);
        });
        p.add(sizeVal);
        p.add(Box.createVerticalStrut(4));
        p.add(slider);

        // Color
        p.add(Box.createVerticalStrut(16));
        p.add(label("COLOR"));
        p.add(Box.createVerticalStrut(6));
        colorPreview = new JLabel();
        colorPreview.setOpaque(true);
        colorPreview.setBackground(currentColor);
        colorPreview.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));
        colorPreview.setBorder(BorderFactory.createLineBorder(new Color(203,213,225)));
        colorPreview.setAlignmentX(CENTER_ALIGNMENT);
        p.add(colorPreview);
        p.add(Box.createVerticalStrut(6));

        JPanel palette = new JPanel(new GridLayout(3, 4, 4, 4));
        palette.setOpaque(false);
        palette.setMaximumSize(new Dimension(150, 80));
        palette.setAlignmentX(CENTER_ALIGNMENT);
        for (Color c : PALETTE) {
            JButton sw = new JButton();
            sw.setBackground(c);
            sw.setPreferredSize(new Dimension(26, 20));
            sw.setBorder(BorderFactory.createLineBorder(new Color(203,213,225), 1));
            sw.setFocusPainted(false);
            sw.addActionListener(e -> applyColor(c));
            palette.add(sw);
        }
        p.add(palette);
        p.add(Box.createVerticalStrut(6));

        JButton pick = new JButton("Custom Color");
        pick.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        pick.setMaximumSize(new Dimension(140, 26));
        pick.setAlignmentX(CENTER_ALIGNMENT);
        pick.setFocusPainted(false);
        pick.addActionListener(e -> {
            Color c = JColorChooser.showDialog(this, "Pick Color", currentColor);
            if (c != null) applyColor(c);
        });
        p.add(pick);

        // Background
        p.add(Box.createVerticalStrut(16));
        p.add(label("BACKGROUND"));
        p.add(Box.createVerticalStrut(6));
        JPanel bgRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        bgRow.setOpaque(false);
        bgRow.setMaximumSize(new Dimension(200, 32));
        Color[] bgs = { Color.WHITE, new Color(241,245,249), new Color(254,243,199),
                        new Color(220,252,231), new Color(30,41,59) };
        for (Color c : bgs) {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(22, 22));
            b.setBackground(c);
            b.setBorder(BorderFactory.createLineBorder(new Color(203,213,225)));
            b.setFocusPainted(false);
            b.addActionListener(e -> canvas.setBackgroundColor(c));
            bgRow.add(b);
        }
        JButton bgCustom = new JButton("...");
        bgCustom.setPreferredSize(new Dimension(28, 22));
        bgCustom.setFocusPainted(false);
        bgCustom.addActionListener(e -> {
            Color c = JColorChooser.showDialog(this, "Background", canvas.getBgColor());
            if (c != null) canvas.setBackgroundColor(c);
        });
        bgRow.add(bgCustom);
        p.add(bgRow);

        p.add(Box.createVerticalGlue());
        return p;
    }

    // ── CANVAS ────────────────────────────────────────────────────────────
    private JPanel buildCanvas() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(new Color(226, 232, 240));
        wrapper.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        canvas = new CanvasPanel(860, 600);
        canvas.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
        canvas.setTool(currentTool);
        wrapper.add(canvas, BorderLayout.CENTER);
        return wrapper;
    }

    // ── FILE HANDLING (Week 12) + EXCEPTION HANDLING (Week 11) ───────────
    private void saveImage() {
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("PNG Image", "png"));
        fc.setSelectedFile(new File("artwork.png"));
        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();
            if (!f.getName().endsWith(".png")) f = new File(f.getAbsolutePath() + ".png");
            try {
                ImageIO.write(canvas.getImage(), "PNG", f);
                JOptionPane.showMessageDialog(this, "Saved to: " + f.getAbsolutePath());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Save failed: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ── HELPERS ───────────────────────────────────────────────────────────
    private void setTool(DrawingTool t) {
        currentTool = t;
        currentTool.setSize(currentSize);
        if (!(t instanceof EraserTool)) currentTool.setColor(currentColor);
        canvas.setTool(currentTool);
    }

    private void applyColor(Color c) {
        currentColor = c;
        colorPreview.setBackground(c);
        roundBrush.setColor(c);
        if (!(currentTool instanceof EraserTool)) currentTool.setColor(c);
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 10));
        l.setForeground(new Color(148,163,184));
        l.setAlignmentX(LEFT_ALIGNMENT);
        return l;
    }

    private JToggleButton toolBtn(String text) {
        JToggleButton b = new JToggleButton(text);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    // METHOD OVERLOADING (Week 7)
    private JButton actionBtn(String text, Color bg, ActionListener al) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        b.addActionListener(al);
        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { new PaintApp(); }
            catch (Exception e) { e.printStackTrace(); }
        });
    }
}
