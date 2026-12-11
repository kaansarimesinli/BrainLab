package Main;

import CustomComponents.CustomButton;
import Games.LevelsPanel;
import java.awt.*;
import javax.swing.*;
import Main.MainFrame;



public class MenuPanel extends JPanel{
    private final MainFrame frame;
    private JLabel brainLabel;
    private CustomButton mamboButton;
    private CustomButton pipesButton;
    private CustomButton atomsButton;
    private CustomButton settingsButton;
    private CustomButton exitButton;
    private CustomButton levelsButton;
    private JPanel buttonsPanel;


    public MenuPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(150,50));
        setBackground(new Color(235, 244, 252));
        
        brainLabel = new JLabel("BRAIN LAB",getWidth()/2);
        brainLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 36));
        
        buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel,BoxLayout.Y_AXIS));
        buttonsPanel.setOpaque(false);
        
        levelsButton = new CustomButton("Levels");
        levelsButton.setMaximumSize(new Dimension(300, 50));
        levelsButton.setAlignmentX(CENTER_ALIGNMENT);
        
        mamboButton = new CustomButton("Mambo (10 Levels)");
        mamboButton.setMaximumSize(new Dimension(300, 50));
        mamboButton.setAlignmentX(CENTER_ALIGNMENT);
        
        pipesButton = new CustomButton("Pipes (10 Levels)");
        pipesButton.setMaximumSize(new Dimension(300, 50));
        pipesButton.setAlignmentX(CENTER_ALIGNMENT);
        
        atomsButton = new CustomButton("Atoms (10 Levels)");
        atomsButton.setMaximumSize(new Dimension(300, 50));
        atomsButton.setAlignmentX(CENTER_ALIGNMENT);
        
        settingsButton = new CustomButton("Settings");
        settingsButton.setMaximumSize(new Dimension(300, 50));
        settingsButton.setAlignmentX(CENTER_ALIGNMENT);
  
        exitButton = new CustomButton("Exit");
        exitButton.setMaximumSize(new Dimension(300,50));
        exitButton.setAlignmentX(CENTER_ALIGNMENT);
        
  

        
       mamboButton.addActionListener((e) -> {
           frame.showScreen(MainFrame.MAMBO);                     
       });
       pipesButton.addActionListener((e) -> {
                      frame.showScreen(MainFrame.PIPES);                                
        });
       atomsButton.addActionListener((e) -> {
                      frame.showScreen(MainFrame.ATOMS);

       });
       settingsButton.addActionListener((e) -> {
           frame.showScreen(MainFrame.SETTINGS);
       });
       levelsButton.addActionListener((e) -> {
           frame.showScreen(MainFrame.LEVELS);
       });
       exitButton.addActionListener((e) -> {
          System.exit(0);
       });
       
        add(brainLabel,BorderLayout.NORTH);
        buttonsPanel.add(mamboButton);
        buttonsPanel.add(Box.createVerticalStrut(30));

        buttonsPanel.add(pipesButton);
        buttonsPanel.add(Box.createVerticalStrut(30));

        buttonsPanel.add(atomsButton);
        buttonsPanel.add(Box.createVerticalStrut(30));

        buttonsPanel.add(settingsButton);
        buttonsPanel.add(Box.createVerticalStrut(30));
        
        buttonsPanel.add(levelsButton);
        buttonsPanel.add(Box.createVerticalStrut(30));
        
        buttonsPanel.add(exitButton);
     
        add(buttonsPanel,BorderLayout.CENTER);
       
    }

    
    
}   
    

