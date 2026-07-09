package com.dsavisualizer.components;

import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * A flat, rounded-corner button with hover/press animation feedback,
 * drawn with Java2D so it does not depend on the platform look-and-feel.
 */
public class RoundedButton extends JButton {

    private Color baseColor;
    private Color hoverColor;
    private Color pressedColor;
    private Color currentColor;
    private int arc = 16;

    public RoundedButton(String text, Color baseColor, Color hoverColor) {
        super(text);
        this.baseColor = baseColor;
        this.hoverColor = hoverColor;
        this.pressedColor = hoverColor.darker();
        this.currentColor = baseColor;

        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(Color.WHITE);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                currentColor = hoverColor;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                currentColor = baseColor;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                currentColor = pressedColor;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                currentColor = getModel().isRollover() ? hoverColor : baseColor;
                repaint();
            }
        });
    }

    public void updateColors(Color baseColor, Color hoverColor) {
        this.baseColor = baseColor;
        this.hoverColor = hoverColor;
        this.pressedColor = hoverColor.darker();
        this.currentColor = baseColor;
        repaint();
    }

    public void setArc(int arc) {
        this.arc = arc;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color fill = isEnabled() ? currentColor : currentColor.darker().darker();
        g2.setColor(fill);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);
        g2.dispose();

        super.paintComponent(g);
    }
}
