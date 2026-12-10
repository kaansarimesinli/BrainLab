package Main;

import CustomComponents.CustomButton;
import java.awt.*;
import javax.swing.*;
import Main.MainFrame;



public class MenuPanel extends JPanel{
    private final MainFrame frame;
    private JLabel brainLabel;
    private CustomButton mamboButton;
    private CustomButton pipesButton;
    private CustomButton atomsButton;
    private CustomButton exitButton;

    public MenuPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(150,100));
        setBackground(new Color(235, 244, 252));
        
        brainLabel = new JLabel("BRAIN LAB",getWidth()/2);
        brainLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 36));
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setOpaque(false);
        mamboButton = new CustomButton("Mambo (10 Levels)");
        mamboButton.setPreferredSize(new Dimension(300, 50));
        pipesButton = new CustomButton("Pipes (10 Levels)");
        pipesButton.setPreferredSize(new Dimension(300, 50));
        atomsButton = new CustomButton("Atoms (10 Levels)");
        atomsButton.setPreferredSize(new Dimension(300, 50));
        exitButton = new CustomButton("Exit");
        
      //  buttonsPanel.setBounds(getWidth()/2, getHeight()/2-mamboButton.getHeight(),mamboButton.getWidth(), mamboButton.getHeight()*3);

        
       mamboButton.addActionListener((e) -> {
           frame.showScreen(MainFrame.MAMBO);                     
       });
       pipesButton.addActionListener((e) -> {
                      frame.showScreen(MainFrame.PIPES);                                
        });
       atomsButton.addActionListener((e) -> {
                      frame.showScreen(MainFrame.ATOMS);

       });
       exitButton.addActionListener((e) -> {
          System.exit(0);
       });
       
        add(brainLabel,BorderLayout.NORTH);
        buttonsPanel.add(mamboButton);
        buttonsPanel.add(pipesButton);
        buttonsPanel.add(atomsButton);
        add(buttonsPanel,BorderLayout.CENTER);
        
        add(exitButton,BorderLayout.PAGE_END);
    }

    
    
}   
    

