package CustomComponents;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CustomButton extends JButton{
    
    private final Color defaultBg = new Color(246, 250, 240);
    
    public CustomButton() {
        this(null, 16, null);
    }
    
    public CustomButton(String text) {
        this(text, 16, null);
    }
    
    public CustomButton(Icon icon) {
        this(null, 16, icon);
    }
     public CustomButton(Image icon) {
        this(null, 16, icon);
    }
    
    public CustomButton(String text, int fontSize) {
        this(text, fontSize, null);
    }
    
    public CustomButton(String text, int fontSize, Icon icon) {
        super(text);
        init(fontSize);
        setIcon(icon);
    }
    
    private void init(int fontSize) {
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setBackground(defaultBg);
        setForeground(Color.BLACK);
        if(getIcon() == null) setFont(new Font("Comic Sans MS", Font.BOLD, fontSize));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setMargin(new Insets(2, 5, 2, 5));
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) { 
                repaint();
            }
            
            @Override
            public void mousePressed(MouseEvent e) {
                repaint();
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                repaint();
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        if(getModel().isPressed()) {
            g2.setColor(defaultBg.darker());
        }else if(getModel().isRollover()) {
            g2.setColor(defaultBg.brighter());
        }else {
            g2.setColor(defaultBg);
        }
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
        
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 20, 20);
        
        g2.dispose();
        
        super.paintComponent(g);
    }

}
