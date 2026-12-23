package components;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Button extends JButton {

    private Color bg = new Color(108, 140, 255);
    private Color fg = new Color(241, 243, 249);
    private int fontSize;

    public Button() {
        this(null, 18);
    }

    public Button(String text) {
        this(text, 18);
    }

    public Button(String text, int fontSize) {
        super(text);
        this.fontSize = fontSize;
        init();
    }

    private void init() {
        setOpaque(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setForeground(fg);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setFont(new Font("Comic Sans MS", Font.BOLD, fontSize));
        setMargin(new Insets(0, 0, 0, 0));
        setIconTextGap(-25);
        setPreferredSize(new Dimension(80, 50));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                repaint();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                repaint();
            }
        });
    }

    public void setBg(Color bg) {
        this.bg = bg;
    }

    public void setFg(Color fg) {
        this.fg = fg;
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // BUTTON SHAPE
        if(getModel().isPressed()) {
            g.setColor(bg.darker());
        }else if(getModel().isRollover()) {
            g.setColor(bg.brighter());
        }else {
            g.setColor(bg);
        }
        g.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);

        g.dispose();

        super.paintComponent(g0);
    }
}
