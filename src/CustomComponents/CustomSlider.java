package CustomComponents;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CustomSlider extends JComponent{

    private final Color defaultBg = new Color(246, 250, 240);
    private JLabel valueLabel = new JLabel("Value: " + getValue());
    private int min;
    private int max;
    private int value;
    private double ratio;
    private int x;
    
    public CustomSlider() {
        this(0, 100, 100);
    }
    
    public CustomSlider(int min, int max) {
        this(min, max, Math.max(min, max));
    }
    
    public CustomSlider(int min, int max, int value) {
        this.min = min;
        this.max = max;
        this.value = Math.max(min, Math.min(max, value));
        init();
    }
    
    public JLabel getValueLabel() {
        return valueLabel;
    }
    
    private void updateLabel() {
        valueLabel.setText("Value: " + getValue());
    }
    
    private int getValue() {
        return value;
    }
    
    private void setValue() {
        value = (int)(ratio * 100);
        updateLabel();
    }
    
    private void updateRatio() {
        ratio = Math.min(1, Math.max(0, (double) x / (getPreferredSize().width - 40)));
        setValue();
    }

    private void init() {
        setOpaque(false);
        setPreferredSize(new Dimension(200, 50));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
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
        g2.setColor(Color.BLACK);
        g2.fillRoundRect(20, 20, Math.min(getPreferredSize().width - 40, Math.max(0, x)), 10, 8, 8);
        // Knob
        g2.setColor(defaultBg);
        g2.fillOval(Math.min(getPreferredSize().width - 35, Math.max(5, x + 5)), 10, 30, 30);
        // Outline
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(3));
        g2.drawOval(Math.min(getPreferredSize().width - 35, Math.max(5, x + 5)), 10, 30, 30);
        
        
        g2.dispose();
    }
    
    
}
