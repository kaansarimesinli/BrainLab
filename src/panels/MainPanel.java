package panels;

import components.Button;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class MainPanel extends JPanel {

    private final Font font = new Font("Comic Sans MS", Font.BOLD, 18);

    public MainPanel() {
        init();
    }

    private void init() {
        setBorder(BorderFactory.createEmptyBorder(6, 8, 12, 8));
        setLayout(new BorderLayout(15, 5));

        // TOP PANEL
        JPanel topPanel = createTopPanel();

        // TOP PANEL -> TITLE
        ImageIcon appIcon = new ImageIcon("src/resources/icons/gameImageIcon.png");
        Image scaledIcon = appIcon.getImage().getScaledInstance(27, 27, Image.SCALE_SMOOTH);

        JLabel title = new JLabel("Brain Lab", new ImageIcon(scaledIcon), JLabel.CENTER);
        title.setHorizontalTextPosition(SwingConstants.RIGHT);
        title.setFont(font);
        title.setForeground(new Color(241, 243, 249));

        // TOP PANEL -> LEVEL TITLE
        JLabel levelTitle = new JLabel(" ");
        levelTitle.setFont(font);
        levelTitle.setForeground(new Color(74, 79, 95));

        // TOP PANEL -> BUTTON PANEL
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 7, 7));
        buttonPanel.setOpaque(false);

        Button exit = new Button("X", 16); // EXIT BUTTON
        exit.setBg(new Color(211, 107, 107));
        exit.setPreferredSize(new Dimension(45, 25));

        exit.addActionListener(e -> {
            System.exit(0);
        });

        Button minimize = new Button("➖"); // MINIMIZE BUTTON
        minimize.setBg(new Color(108, 140, 255));
        minimize.setFont(new Font("Comic Sans", Font.BOLD, 16));
        minimize.setPreferredSize(new Dimension(45, 25));
        minimize.addActionListener(e -> {
            ((JFrame) SwingUtilities.getWindowAncestor(this)).setState(Frame.ICONIFIED);
        });

        buttonPanel.add(minimize);
        buttonPanel.add(exit);

        // TOP PANEL ADDING
        topPanel.add(title, BorderLayout.WEST);
        topPanel.add(levelTitle, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);
        add(new InnerPanel(), BorderLayout.CENTER);
    }

    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setPreferredSize(new Dimension(800, 35));
        Point[] clickPoint = {null};
        topPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                clickPoint[0] = e.getPoint();
            }
        });
        topPanel.addMouseMotionListener(new MouseAdapter() {

            @Override
            public void mouseDragged(MouseEvent e) {
                Window window = SwingUtilities.getWindowAncestor(MainPanel.this);
                int newX = e.getXOnScreen() - clickPoint[0].x;
                int newY = e.getYOnScreen() - clickPoint[0].y;
                window.setLocation(newX, newY);
            }
        });
        return topPanel;
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(13, 14, 17));
        g.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 40, 40));
    }

}

