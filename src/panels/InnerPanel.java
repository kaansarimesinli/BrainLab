package panels;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import components.Navigator;

public class InnerPanel extends JPanel{

    public InnerPanel() {
        init();
    }

    private void init() {
        setOpaque(false);
        CardLayout cards = new CardLayout();
        setLayout(cards);
        Navigator nav = name -> cards.show(this, name);
        MamboPanel mamboPanel = new MamboPanel(nav);
        AtomsPanel atomsPanel = new AtomsPanel(nav);
        PipesPanel pipesPanel = new PipesPanel(nav);
        add(new MenuPanel(nav), "menu");
        add(mamboPanel.getLevelPanel(), "mamboLevelPanel");
        add(atomsPanel.getLevelPanel(), "atomsLevelPanel");
        add(pipesPanel.getLevelPanel(), "pipesLevelPanel");
        add(mamboPanel, "mambo");
        add(atomsPanel, "atoms");
        add(pipesPanel, "pipes");
        add(new SettingsPanel(nav), "settings");

    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
    }
}
