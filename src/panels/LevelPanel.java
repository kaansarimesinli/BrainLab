package panels;

import components.Navigator;
import components.Button;
import components.Level;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.function.IntConsumer;
import java.awt.geom.RoundRectangle2D;

public class LevelPanel extends JPanel{

    private final Navigator nav;
    private int collectedStars;
    private final ImageIcon ZERO_STAR = new ImageIcon("src/resources/icons/0_starImage.png");
    private final ImageIcon ONE_STAR = new ImageIcon("src/resources/icons/1_starImage.png");
    private final ImageIcon TWO_STAR = new ImageIcon("src/resources/icons/2_starImage.png");
    private final ImageIcon THREE_STAR = new ImageIcon("src/resources/icons/3_starImage.png");
    private final ArrayList<Button> levelButtons = new ArrayList<>(10);
    private final ArrayList<Level> levels = new ArrayList<>(10);
    private JLabel collectedStarsLabel;
    private String gameName;
    private IntConsumer onLevelSelected;

    public LevelPanel(Navigator nav) {
        this.nav = nav;
        init();
    }

    private void init() {
        setLayout(new BorderLayout(15, 45));
        setBorder(BorderFactory.createEmptyBorder(15, 8, 55, 8));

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

        JLabel levelLabel = new JLabel("Levels", JLabel.CENTER);
        levelLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 50));
        levelLabel.setForeground(new Color(241, 243, 248));

        northPanel.add(backButton);
        northPanel.add(Box.createHorizontalStrut(240));
        northPanel.add(levelLabel);

        // CENTER PANEL
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        centerPanel.setOpaque(false);

        for(int i = 0; i < 10; i++) {
            levels.add(new Level());
            levelButtons.add(levelButtonCreator(i + 1, ZERO_STAR));
            centerPanel.add(levelButtons.get(i));
        }

        // SOUTH PANEL
        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        southPanel.setOpaque(false);

        collectedStarsLabel = new JLabel(String.format("Collected Stars: %d / 30", collectedStars));
        collectedStarsLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 50));
        collectedStarsLabel.setForeground(new Color(241, 243, 248));

        southPanel.add(collectedStarsLabel);

        add(northPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

    }

    private Button levelButtonCreator(int level, ImageIcon icon) {
        Button tempButton = new Button(String.format("%d", level), 32);
        tempButton.setPreferredSize(new Dimension(120, 120));
        tempButton.setForeground(new Color(241, 243, 248));
        tempButton.setBg(new Color(37, 44, 58));
        tempButton.setIconTextGap(-15);
        tempButton.setVerticalTextPosition(SwingConstants.TOP);
        tempButton.setHorizontalTextPosition(SwingConstants.CENTER);
        Image scaledIcon = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        tempButton.setIcon(new ImageIcon(scaledIcon));
        tempButton.addActionListener(e -> {
            if (onLevelSelected != null) {
                onLevelSelected.accept(level);
            }
            if (gameName != null) {
                nav.show(gameName);
            }
        });
        return tempButton;
    }

    public void setGame(String gameName, IntConsumer onLevelSelected) {
        this.gameName = gameName;
        this.onLevelSelected = onLevelSelected;
    }

    public void setLevelStar(int level, int star) {
        if (level < 1 || level > levels.size()) return;
        Level lv = levels.get(level - 1);
        if (star > lv.getStar()) {
            lv.setStar(star);
            levelButtons.get(level - 1).setIcon(getStarIcon(star));
            collectedStars = 0;
            for (Level item : levels) {
                collectedStars += item.getStar();
            }
            collectedStarsLabel.setText(String.format("Collected Stars: %d / 30", collectedStars));
        }
    }

    private ImageIcon getStarIcon(int star) {
        ImageIcon icon;
        switch (star) {
            case 0 -> icon = ZERO_STAR;
            case 1 -> icon = ONE_STAR;
            case 2 -> icon = TWO_STAR;
            case 3 -> icon = THREE_STAR;
            default -> {
                return null;
            }
        }
        Image scaledIcon = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledIcon);
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(23, 26, 33));
        g.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }
}
