package panels;

import components.Navigator;
import levels.MamboLevels;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class MamboPanel extends GamePanel{

    private final Navigator nav;

    public MamboPanel(Navigator nav) {
        this.nav = nav;
        super(nav);
    }

    private void init() {
        setLayout(new BorderLayout(15, 45));
        setBorder(BorderFactory.createEmptyBorder(15, 8, 12, 8));


    }

    @Override
    protected String getGameName() {
        return "mambo";
    }

    @Override
    protected String getRulesText() {
        return "Fill each row and column with equal circles &amp; squares. No 3 identical shapes in a row. (=) same, (x) different.";
    }

    @Override
    protected int getParTime(int level) {
        return MamboLevels.PAR_TIMES[level - 1];
    }

    @Override
    protected BoardPanel createLevel(int level, Runnable onSolved) {
        return new MamboBoard(MamboLevels.LEVELS[level - 1], MamboLevels.SOLUTIONS[level - 1], onSolved);
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(23, 26, 33));
        g.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }
}
