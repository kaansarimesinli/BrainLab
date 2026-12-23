package panels;

import components.Navigator;
import components.Button;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;

public abstract class GamePanel extends JPanel {

    private final LevelPanel levelPanel;
    private final Navigator nav;
    private static final int LEVEL_COUNT = 10;
    private final CardLayout levelCards = new CardLayout();
    private final JPanel levelContainer = new JPanel(levelCards);
    private final BoardPanel[] boards = new BoardPanel[LEVEL_COUNT];
    private final JLabel levelTitle = new JLabel("Level 1", JLabel.CENTER);
    private final JLabel timeLabel = new JLabel("00:00", JLabel.CENTER);
    private final JLabel resultTitle = new JLabel(" ", JLabel.CENTER);
    private final JLabel resultStars = new JLabel("", JLabel.CENTER);
    private final JLabel resultTime = new JLabel(" ", JLabel.CENTER);
    private final Button nextButton = new Button("Next", 26);
    private final Button hintButton = new Button("Hint", 18);
    private final Button eraserButton = new Button("Eraser", 18);
    private final Button undoButton = new Button("Undo", 18);
    private final JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 4));
    private HowToPlayPanel tutorialPanel;
    private boolean tutorialSeen;
    private final Timer timer = new Timer(1000, e -> tick());
    private int currentLevel = 1;
    private int seconds;
    private int openCount;

    protected GamePanel(Navigator nav) {
        this.nav = nav;
        this.levelPanel = new LevelPanel(nav);
        init();
        initGame();
    }

    public LevelPanel getLevelPanel() {
        return levelPanel;
    }

    private void init() {
        setLayout(new BorderLayout(15, 20));
        setBorder(BorderFactory.createEmptyBorder(15, 8, 12, 8));
    }

    private void initGame() {
        levelPanel.setGame(getGameName(), this::openLevel);

        // NORTH PANEL
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.setOpaque(false);

        Button backButton = new Button();
        backButton.setPreferredSize(new Dimension(70, 70));
        backButton.setBg(new Color(108, 140, 255));
        ImageIcon backIcon = new ImageIcon("src/resources/icons/backButtonImage.png");
        Image scaledBackIcon = backIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        backButton.setIcon(new ImageIcon(scaledBackIcon));
        backButton.addActionListener(e -> {
            timer.stop();
            if (tutorialPanel != null) tutorialPanel.stop();
            nav.show(getGameName() + "LevelPanel");
        });

        JPanel backPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        backPanel.setOpaque(false);
        backPanel.setPreferredSize(new Dimension(130, 70));
        backPanel.add(backButton);

        levelTitle.setFont(new Font("Comic Sans MS", Font.BOLD, 50));
        levelTitle.setForeground(new Color(241, 243, 248));

        timeLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 30));
        timeLabel.setForeground(new Color(241, 243, 248));
        timeLabel.setPreferredSize(new Dimension(130, 70));

        northPanel.add(backPanel, BorderLayout.WEST);
        northPanel.add(levelTitle, BorderLayout.CENTER);
        northPanel.add(timeLabel, BorderLayout.EAST);

        // CENTER PANEL
        JPanel centerPanel = new JPanel(new BorderLayout(0, 8));
        centerPanel.setOpaque(false);

        tutorialPanel = new HowToPlayPanel(getGameName(), this::finishTutorial);
        levelContainer.setOpaque(false);
        levelContainer.add(tutorialPanel, "tutorial");
        levelContainer.add(createResultPanel(), "result");

        // BOTTOM TOOL BAR (HINT / ERASER / UNDO) + RULES
        initControlsPanel();

        JLabel rulesLabel = new JLabel("<html><div style='text-align:center'>" + getRulesText() + "</div></html>", JLabel.CENTER);
        rulesLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        rulesLabel.setForeground(new Color(140, 146, 165));

        JPanel southPanel = new JPanel(new BorderLayout(0, 4));
        southPanel.setOpaque(false);
        southPanel.add(controlsPanel, BorderLayout.NORTH);
        southPanel.add(rulesLabel, BorderLayout.SOUTH);

        centerPanel.add(levelContainer, BorderLayout.CENTER);
        centerPanel.add(southPanel, BorderLayout.SOUTH);

        add(northPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
    }

    private void initControlsPanel() {
        controlsPanel.setOpaque(false);

        styleToolButton(hintButton, new Color(37, 44, 58), createHintIcon());
        hintButton.addActionListener(e -> {
            BoardPanel board = activeBoard();
            if (board != null) {
                board.setEraserMode(false);
                board.hint();
            }
        });

        styleToolButton(eraserButton, new Color(37, 44, 58), createEraserIcon());
        eraserButton.addActionListener(e -> {
            BoardPanel board = activeBoard();
            if (board != null) {
                board.setEraserMode(!board.isEraserMode());
            }
        });

        styleToolButton(undoButton, new Color(37, 44, 58), createUndoIcon());
        undoButton.addActionListener(e -> {
            BoardPanel board = activeBoard();
            if (board != null) {
                board.undo();
            }
        });

        controlsPanel.add(hintButton);
        controlsPanel.add(eraserButton);
        controlsPanel.add(undoButton);
    }

    private void styleToolButton(Button button, Color bg, Icon icon) {
        button.setPreferredSize(new Dimension(140, 44));
        button.setBg(bg);
        button.setForeground(new Color(241, 243, 248));
        button.setIcon(icon);
        button.setIconTextGap(10);
        button.setHorizontalTextPosition(SwingConstants.RIGHT);
        button.setVerticalTextPosition(SwingConstants.CENTER);
    }

    private BoardPanel activeBoard() {
        return (currentLevel >= 1 && currentLevel <= LEVEL_COUNT) ? boards[currentLevel - 1] : null;
    }

    private void syncControls() {
        BoardPanel board = activeBoard();
        if (board == null) return;
        boolean playing = !board.isFinished();
        hintButton.setEnabled(playing);
        eraserButton.setEnabled(playing);
        eraserButton.setBg(board.isEraserMode() ? new Color(211, 107, 107) : new Color(37, 44, 58));
        undoButton.setEnabled(board.canUndo());
        undoButton.setBg(board.canUndo() ? new Color(108, 140, 255) : new Color(37, 44, 58));
    }

    private JPanel createResultPanel() {
        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setOpaque(false);

        resultTitle.setFont(new Font("Comic Sans MS", Font.BOLD, 45));
        resultTitle.setForeground(new Color(241, 243, 248));
        resultTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        resultStars.setAlignmentX(Component.CENTER_ALIGNMENT);

        resultTime.setFont(new Font("Comic Sans MS", Font.BOLD, 28));
        resultTime.setForeground(new Color(241, 243, 248));
        resultTime.setAlignmentX(Component.CENTER_ALIGNMENT);

        // RESULT PANEL -> BUTTONS
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

        Button levelsButton = new Button("Levels", 26);
        levelsButton.setPreferredSize(new Dimension(150, 60));
        levelsButton.setBg(new Color(37, 44, 58));
        levelsButton.addActionListener(e -> {
            nav.show(getGameName() + "LevelPanel");
        });

        Button retryButton = new Button("Retry", 26);
        retryButton.setPreferredSize(new Dimension(150, 60));
        retryButton.setBg(new Color(108, 140, 255));
        retryButton.addActionListener(e -> {
            openLevel(currentLevel);
        });

        nextButton.setPreferredSize(new Dimension(150, 60));
        nextButton.setBg(new Color(67, 160, 71));
        nextButton.addActionListener(e -> {
            if (currentLevel < LEVEL_COUNT) openLevel(currentLevel + 1);
        });

        buttonPanel.add(levelsButton);
        buttonPanel.add(retryButton);
        buttonPanel.add(nextButton);

        resultPanel.add(Box.createVerticalGlue());
        resultPanel.add(resultTitle);
        resultPanel.add(Box.createVerticalStrut(10));
        resultPanel.add(resultStars);
        resultPanel.add(Box.createVerticalStrut(10));
        resultPanel.add(resultTime);
        resultPanel.add(Box.createVerticalStrut(35));
        resultPanel.add(buttonPanel);
        resultPanel.add(Box.createVerticalGlue());
        return resultPanel;
    }

    // EVERY LEVEL IS A NEW CARD -> "level1" ... "level10"
    public void openLevel(int level) {
        if (level < 1 || level > LEVEL_COUNT) return;
        timer.stop();
        tutorialPanel.stop();
        currentLevel = level;
        int token = ++openCount;

        if (boards[level - 1] != null) {
            levelContainer.remove(boards[level - 1]);
        }
        boards[level - 1] = createLevel(level, () -> levelCompleted(token));
        boards[level - 1].setOnStateChanged(this::syncControls);
        levelContainer.add(boards[level - 1], "level" + level);

        seconds = 0;
        timeLabel.setText(formatTime(seconds));

        if (!tutorialSeen) {
            levelCards.show(levelContainer, "tutorial");
            controlsPanel.setVisible(false);
            levelTitle.setText("How to Play");
            tutorialPanel.start();
        } else {
            levelCards.show(levelContainer, "level" + level);
            controlsPanel.setVisible(true);
            syncControls();
            levelTitle.setText("Level " + level);
            timer.start();
        }
        levelContainer.revalidate();
        levelContainer.repaint();
    }

    private void finishTutorial() {
        tutorialPanel.stop();
        tutorialSeen = true;
        levelCards.show(levelContainer, "level" + currentLevel);
        controlsPanel.setVisible(true);
        syncControls();
        levelTitle.setText("Level " + currentLevel);
        seconds = 0;
        timeLabel.setText(formatTime(seconds));
        timer.start();
        levelContainer.revalidate();
        levelContainer.repaint();
    }

    private void levelCompleted(int token) {
        if (token != openCount) return;
        timer.stop();

        int par = getParTime(currentLevel);
        int star = (seconds <= par) ? 3 : (seconds <= par * 2) ? 2 : 1;
        levelPanel.setLevelStar(currentLevel, star);

        resultTitle.setText("Level " + currentLevel + " Completed!");
        ImageIcon starIcon = new ImageIcon("src/resources/icons/" + star + "_starImage.png");
        resultStars.setIcon(new ImageIcon(starIcon.getImage().getScaledInstance(220, 220, Image.SCALE_SMOOTH)));
        resultTime.setText("Time: " + formatTime(seconds));
        nextButton.setVisible(currentLevel < LEVEL_COUNT);

        // SHOW THE SOLVED BOARD FOR A MOMENT, THEN THE RESULT CARD
        Timer delay = new Timer(700, e -> {
            if (token == openCount) {
                controlsPanel.setVisible(false);
                levelCards.show(levelContainer, "result");
            }
        });
        delay.setRepeats(false);
        delay.start();
    }

    private void tick() {
        seconds++;
        timeLabel.setText(formatTime(seconds));
    }

    private String formatTime(int totalSeconds) {
        return String.format("%02d:%02d", totalSeconds / 60, totalSeconds % 60);
    }

    private Icon createHintIcon() {
        return new Icon() {
            @Override
            public int getIconWidth() { return 22; }
            @Override
            public int getIconHeight() { return 22; }
            @Override
            public void paintIcon(Component c, Graphics g0, int x, int y) {
                Graphics2D g = (Graphics2D) g0.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(new Color(255, 214, 102));
                g.fill(new Ellipse2D.Double(x + 4, y + 2, 14, 14));
                g.setColor(new Color(241, 243, 248));
                g.fill(new RoundRectangle2D.Double(x + 7, y + 15, 8, 5, 3, 3));
                g.dispose();
            }
        };
    }

    private Icon createEraserIcon() {
        return new Icon() {
            @Override
            public int getIconWidth() { return 22; }
            @Override
            public int getIconHeight() { return 22; }
            @Override
            public void paintIcon(Component c, Graphics g0, int x, int y) {
                Graphics2D g = (Graphics2D) g0.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.rotate(Math.toRadians(-30), x + 11, y + 11);
                g.setColor(new Color(241, 243, 248));
                g.fill(new RoundRectangle2D.Double(x + 3, y + 6, 16, 10, 4, 4));
                g.setColor(new Color(211, 107, 107));
                g.fill(new RoundRectangle2D.Double(x + 3, y + 6, 7, 10, 4, 4));
                g.dispose();
            }
        };
    }

    private Icon createUndoIcon() {
        return new Icon() {
            @Override
            public int getIconWidth() { return 22; }
            @Override
            public int getIconHeight() { return 22; }
            @Override
            public void paintIcon(Component c, Graphics g0, int x, int y) {
                Graphics2D g = (Graphics2D) g0.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(new Color(241, 243, 248));
                g.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.draw(new Arc2D.Double(x + 5, y + 6, 13, 12, 0, 190, Arc2D.OPEN));
                Path2D head = new Path2D.Double();
                head.moveTo(x + 3, y + 9);
                head.lineTo(x + 7, y + 13);
                head.lineTo(x + 10, y + 8);
                g.draw(head);
                g.draw(new Line2D.Double(x + 11, y + 18, x + 15, y + 18));
                g.dispose();
            }
        };
    }

    protected abstract String getGameName();

    protected abstract String getRulesText();

    protected abstract int getParTime(int level);

    protected abstract BoardPanel createLevel(int level, Runnable onSolved);

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(23, 26, 33));
        g.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }

}
