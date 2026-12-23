package panels;

import components.Button;
import components.Navigator;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class MenuPanel extends JPanel {

    private final Navigator nav;

    public MenuPanel(Navigator nav) {
        this.nav = nav;
        init();
    }

    private void init() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(50, 8, 12, 8));

        // CENTER PANEL
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 30));
        centerPanel.setOpaque(false);


        // CENTER PANEL -> GAME BUTTONS
        components.Button mamboButton = new components.Button("Mambo", 35); // MAMBO BUTTON
        gameButtonInitalizer(mamboButton, "src/resources/icons/mamboImage.png");
        mamboButton.addActionListener(e -> {
            nav.show("mamboLevelPanel");
        });

        components.Button atomsButton = new components.Button("Atoms", 35); // ATOMS BUTTON
        gameButtonInitalizer(atomsButton, "src/resources/icons/atomsImage.png");
        atomsButton.addActionListener(e -> {
            nav.show("atomsLevelPanel");
        });

        components.Button pipesButton = new components.Button("Pipes", 35); // PIPES BUTTON
        gameButtonInitalizer(pipesButton, "src/resources/icons/pipesImage.png");
        pipesButton.addActionListener(e -> {
            nav.show("pipesLevelPanel");
        });

        // CENTER PANEL ADDING
        centerPanel.add(mamboButton);
        centerPanel.add(atomsButton);
        centerPanel.add(pipesButton);

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setOpaque(false);
        bottomPanel.setPreferredSize(new Dimension(800, 75));

        ImageIcon settingsImage = new ImageIcon("src/resources/icons/settingsImage.png");
        Image settingsIcon = settingsImage.getImage().getScaledInstance(65, 65, Image.SCALE_SMOOTH);

        components.Button settingsButton = new components.Button(); // SETTINGS BUTTON
        settingsButton.setPreferredSize(new Dimension(65, 65));
        settingsButton.setIcon(new ImageIcon(settingsIcon));
        settingsButton.addActionListener(e -> {
            nav.show("settings");
        });

        //  BOTTOM PANEL ADDING
        bottomPanel.add(settingsButton);

        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void gameButtonInitalizer(Button button, String fileName) {
        button.setPreferredSize(new Dimension(250, 250));
        button.setForeground(new Color(241, 243, 248));
        button.setBg(new Color(37, 44, 58));
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        ImageIcon icon = new ImageIcon(fileName);
        Image scaledIcon = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        button.setIcon(new ImageIcon(scaledIcon));
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(23, 26, 33));
        g.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }

}
