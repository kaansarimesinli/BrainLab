package panels;

import components.Navigator;
import levels.AtomsLevels;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class AtomsPanel extends GamePanel{

    private final Navigator nav;

    public AtomsPanel(Navigator nav) {
        this.nav = nav;
        super(nav);
    }

    private void init() {
        setLayout(new BorderLayout(15, 45));
        setBorder(BorderFactory.createEmptyBorder(15, 8, 12, 8));
    }

    @Override
    protected String getGameName() {
        return "atoms";
    }

    @Override
    protected String getRulesText() {
        return "Connect all atoms with 1 or 2 bonds matching each number. Bonds cannot cross. (Click two atoms or drag)";
    }

    @Override
    protected int getParTime(int level) {
        return AtomsLevels.PAR_TIMES[level - 1];
    }

    @Override
    protected BoardPanel createLevel(int level, Runnable onSolved) {
        return new AtomsBoard(AtomsLevels.LEVELS[level - 1], AtomsLevels.SOLUTIONS[level - 1], onSolved);
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(23, 26, 33));
        g.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }
}
