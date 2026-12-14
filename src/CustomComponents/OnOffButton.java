package CustomComponents;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class OnOffButton extends JComponent{

    private final Color ON_COLOR, OFF_COLOR;
    private Color color;
    private boolean isOn;
    private int circleX;
    private Timer timer;
    
    public OnOffButton(Color ON_COLOR, Color OFF_COLOR, boolean isOn) {
        this.ON_COLOR = ON_COLOR;
        this.OFF_COLOR = OFF_COLOR;
        this.isOn = isOn;        
        if(isOn) {
            color = ON_COLOR;
            circleX = 42;
        }else {
            color = OFF_COLOR;
            circleX = 12;
        }
        init();
    }
    
    public boolean isOn() {
        return isOn;
    }
    
    private void init() {
        setOpaque(false);
        setPreferredSize(new Dimension(80, 40));
        timer = new Timer(4, e -> {
            if(isOn) {
                circleX += 2;
                if(circleX >= 42) {
                    circleX = 42;
                    timer.stop();
                }
                repaint();
            }else {
                circleX -= 2;
                if(circleX <= 12) {
                    circleX = 12;
                    timer.stop();
                }
                repaint();
            }
        });
        switcher();
    }
    
    private void switcher() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                isOn = !isOn;
                if(isOn) {
                    color = ON_COLOR;
                }else {
                    color = OFF_COLOR;
                }
                ThemeColors.isDark = isOn();
                timer.start();
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2.setColor(color);
        g2.fillRoundRect(10, 5, 60, 30, 30, 30);
        
        g2.setColor(Color.WHITE);
        g2.fillOval(circleX, 7, 26, 26);
    }
}
