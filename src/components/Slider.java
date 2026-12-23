package components;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class Slider extends JComponent {

    private final EventListenerList listenerList = new EventListenerList();
    private final Color color = new Color(108, 140, 255);
    private int value = 100;
    private double ratio;
    private int x;

    public Slider() {
        init();
    }

    public int getValue() {
        return value;
    }

    private void setValue() {
        value = (int) (ratio * 100);
        fireStateChanged();
    }

    private void updateRatio() {
        ratio = Math.clamp((float) x / (getPreferredSize().width - 40), 0, 1);
        setValue();
    }

    private void init() {
        setOpaque(false);
        setPreferredSize(new Dimension(300, 50));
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

    public void addChangeListener(ChangeListener l) {
        listenerList.add(ChangeListener.class, l);
    }

    public void removeChangeListener(ChangeListener listener) {
        listenerList.remove(ChangeListener.class, listener);
    }

    protected void fireStateChanged() {
        ChangeEvent event = new ChangeEvent(this);

        for (ChangeListener listener :
                listenerList.getListeners(ChangeListener.class)) {

            listener.stateChanged(event);
        }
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
        g2.setColor(color);
        g2.fillRoundRect(20, 20, Math.clamp(x, 0, getPreferredSize().width - 40), 10, 8, 8);
        // Knob
        g2.setColor(color);
        g2.fillOval(Math.clamp(x + 5, 5, getPreferredSize().width - 35), 10, 30, 30);

        g2.dispose();
    }
}
