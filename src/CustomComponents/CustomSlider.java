package CustomComponents;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CustomSlider extends JComponent{

    private final Color circleColor = ThemeColors.background();
    private final Color outlineColor = ThemeColors.text();
    private int value = 100;
    private double ratio;
    private int x;

    public CustomSlider() {
        init();
    }
 
    private int getValue() {
        return value;
    }
    
    private void setValue() {
        value = (int)(ratio * 100);
    }
    
    private void updateRatio() {
        ratio = Math.min(1, Math.max(0, (double) x / (getPreferredSize().width - 40)));
        setValue();
    }

    private void init() {
        setOpaque(false);
        setPreferredSize(new Dimension(200, 50));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        x = getPreferredSize().width - 40;
        updateRatio();
        
        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                x = e.getX() - 20;
                repaint();
                updateRatio();
            }
        });
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                x = e.getX() - 20;
                repaint();
                updateRatio();
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Default Line
        g2.setColor(Color.GRAY);
        g2.fillRoundRect(20, 20, getPreferredSize().width - 40, 10, 8, 8);
        g2.setColor(Color.DARK_GRAY);
        g2.drawRoundRect(20, 20, getPreferredSize().width - 40, 10, 8, 8);
        // Main Line
        g2.setColor(outlineColor);
        g2.fillRoundRect(20, 20, Math.min(getPreferredSize().width - 40, Math.max(0, x)), 10, 8, 8);
        // Knob
        g2.setColor(circleColor);
        g2.fillOval(Math.min(getPreferredSize().width - 35, Math.max(5, x + 5)), 10, 30, 30);
        // Outline
        g2.setColor(outlineColor);
        g2.setStroke(new BasicStroke(3));
        g2.drawOval(Math.min(getPreferredSize().width - 35, Math.max(5, x + 5)), 10, 30, 30);
        
        
        g2.dispose();
    }
    
    
}
