package FunctionalPanels;

import CustomComponents.*;
import Main.MainFrame;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SettingsPanel extends JPanel {
    private MainFrame frame;
    private ImageIcon icon = new ImageIcon("src/icons/backIcon.png");
    private Image scaledImage = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
    private JPanel northPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15)); 
    private JPanel centerPanel = new JPanel();
    private JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    private JLabel settingsLabel = new JLabel("Settings");    
    private CustomButton backButton = new CustomButton(new ImageIcon(scaledImage));  
    
    private JLabel volumeLabel = new JLabel("Volume");
    private CustomSlider volumeSlider = new CustomSlider();
    
    private CustomButton languagesButton = new CustomButton("Languages");
    private JLabel nightModeLabel = new JLabel("Night Mode");
    public static OnOffButton nightMode = new OnOffButton(new Color(16, 22, 38), new Color(252, 242, 207), false);
    
    public SettingsPanel(MainFrame frame) {
        this.frame= frame;
        
        setLayout(new BorderLayout(15, 45));
        setBackground(new Color(235, 244, 252));
        componentsProps();
    
    }
 
    private void componentsProps() {
        northPanel.setOpaque(false);
        centerPanel.setOpaque(false);
        southPanel.setOpaque(false);
        
        settingsLabel.setFont(new Font("Comic Sans MS",Font.BOLD,36));
        settingsLabel.setAlignmentX(CENTER_ALIGNMENT);
        
        backButton.setPreferredSize(new Dimension(60, 60));
        backButton.addActionListener((e) -> {
            frame.showScreen(MainFrame.MENU);  
        });
        
        volumeLabel.setFont(new Font("Comic Sans MS",Font.BOLD, 22));
        languagesButton.setPreferredSize(new Dimension(300, 50));
        nightModeLabel.setFont(new Font("Comic Sans MS",Font.BOLD, 22));        
        centerPanel.add(volumeLabel); centerPanel.add(volumeSlider);
        centerPanel.add(languagesButton);
        
        southPanel.setPreferredSize(new Dimension(600, 200));
        southPanel.add(nightModeLabel); southPanel.add(nightMode);
        
        northPanel.add(backButton);
        northPanel.add(Box.createHorizontalStrut(105));
        northPanel.add(settingsLabel);
        add(northPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);
    }
    
}
