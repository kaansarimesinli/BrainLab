package panels;

import components.AudioManager;
import components.Navigator;
import components.Button;
import components.Slider;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class SettingsPanel extends JPanel{

    private final Navigator nav;

    public SettingsPanel(Navigator nav) {
        this.nav = nav;
        init();
    }

    private void init() {
        setLayout(new BorderLayout(15, 80));
        setBorder(BorderFactory.createEmptyBorder(15, 8, 12, 8));

        // NORTH PANEL
        JPanel northPanel = new JPanel();
        northPanel.setLayout(new BoxLayout(northPanel, BoxLayout.X_AXIS));
        northPanel.setOpaque(false);

        Button backButton = new Button();
        backButton.setPreferredSize(new Dimension(70, 70));
        backButton.setBg(new Color(108, 140, 255));
        ImageIcon backIcon = new ImageIcon("src/resources/icons/backButtonImage.png");
        Image scaledBackIcon = backIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        backButton.setIcon(new ImageIcon(scaledBackIcon));
        backButton.addActionListener(e -> {
            nav.show("menu");
        });

        JLabel settingsLabel = new JLabel("Settings", JLabel.CENTER);
        settingsLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 50));
        settingsLabel.setForeground(new Color(241, 243, 248));

        northPanel.add(backButton);
        northPanel.add(Box.createHorizontalStrut(220));
        northPanel.add(settingsLabel);

        // CENTER PANEL
        JPanel centerPanel = new JPanel(new FlowLayout());
        centerPanel.setOpaque(false);

        // CENTER PANEL -> COMPONENTS
        JLabel volumeLabel = new JLabel("Volume");
        volumeLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 26));
        volumeLabel.setForeground(Color.WHITE);

        Slider volumeSlider = new Slider();
        AudioManager audioManager = new AudioManager();
        audioManager.play("src/resources/sounds/gameSound.wav");
        volumeSlider.addChangeListener(e -> {
            audioManager.setVolume(volumeSlider.getValue() / 100f);
        });

        centerPanel.add(volumeLabel);
        centerPanel.add(volumeSlider);

        add(northPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(23, 26, 33));
        g.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }
}
