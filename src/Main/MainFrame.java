package Main;

import Games.*;
import Games.LevelsPanel;
import Games.MamboPanel;
import Games.PipesPanel;
import Main.*;
import java.awt.*;
import javax.swing.*;

public class MainFrame extends JFrame{
    public final ImageIcon image = new ImageIcon("src/icons/gameIcon.png");

    public static final String PIPES = "PIPES";
    public static final String MAMBO = "MAMBO";
    public static final String ATOMS = "ATOMS";
    public static final String SETTINGS = "SETTINGS";
    public static final String MENU = "MENU";
    public static final String LEVELS = "LEVELS";
    
    
    public static final CardLayout cards = new CardLayout();
    public final JPanel cardPanel = new JPanel(cards);
    
    private final AtomsPanel atomsPanel;
    private final MamboPanel mamboPanel;
    private final PipesPanel pipesPanel;
    private final SettingsPanel settingsPanel;
    private final LevelsPanel levelsPanel;
    private final MenuPanel menuPanel ;

    
    public MainFrame() {
        super("Brain Lab");         
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600,600);
        setLocationRelativeTo(null);
        setResizable(false);
        setIconImage(image.getImage());

        atomsPanel = new AtomsPanel(this);
        mamboPanel = new MamboPanel(this);
        pipesPanel = new PipesPanel(this);
        settingsPanel = new SettingsPanel(this);
        levelsPanel = new LevelsPanel(this,"Levels");
        menuPanel = new MenuPanel(this);
        
        cardPanel.add(menuPanel,MENU);
        cardPanel.add(mamboPanel,MAMBO);
        cardPanel.add(pipesPanel,PIPES);
        cardPanel.add(atomsPanel,ATOMS);
        cardPanel.add(levelsPanel,LEVELS);
        cardPanel.add(settingsPanel,SETTINGS);
        
        add(cardPanel);
        showScreen(MENU);
        setVisible(true);
       

    }
    public void showScreen(String screenName) {
        cards.show(cardPanel, screenName);
        cardPanel.revalidate();
        cardPanel.repaint();
    }
    
}
