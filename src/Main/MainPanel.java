package Main;

import CustomComponents.CustomButton;
import java.awt.*;
import javax.swing.*;
import Main.MainFrame;



public class MainPanel extends JPanel{
    private final MainFrame frame;
    CustomButton mamboButton = new CustomButton("Mambo");
    CustomButton pipesButton = new CustomButton("Pipes");
    CustomButton atomsButton = new CustomButton("Atoms");
    
    CustomButton exitButton = new CustomButton("Exit");

    public MainPanel(MainFrame frame) {
        this.frame = frame;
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

        add(mamboButton);
        add(pipesButton);
        add(atomsButton);
        add(exitButton);
    }

    
    
}   
    

