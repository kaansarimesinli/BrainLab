package Games;

import CustomComponents.*;
import Main.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class LevelsPanel extends JPanel {
    private final MainFrame frame;
    private JPanel northPanel;
    private JPanel centerPanel;
    private JPanel southPanel;
    private JPanel buttonsPanel;
    private JLabel textLabel;
    private ArrayList<CustomButton> buttons;    
    private CustomButton backButton;
    private ImageIcon backIcon;
    private Image scaledImage;
    
    public LevelsPanel(MainFrame frame,String text) {
        this.frame = frame;
        backIcon = new ImageIcon("src/icons/backIcon.png");
        scaledImage = backIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        setBackground(new Color(235, 244, 252));
        textLabel = new JLabel(text);
        textLabel.setFont(new Font("Comic Sans MS",Font.BOLD,36));
        buttons = new ArrayList<>();
        setLayout(new BorderLayout(15, 15));
        
        northPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        buttonsPanel = new JPanel(new GridLayout(2,5,10,10));
        centerPanel = new JPanel();
        southPanel = new JPanel();
        
        northPanel.setOpaque(false);
        centerPanel.setOpaque(false);
        southPanel.setOpaque(false);
        buttonsPanel.setOpaque(false);
        
        backButton = new CustomButton(new ImageIcon(scaledImage));
        backButton.setPreferredSize(new Dimension(60,60));
        backButton.addActionListener((e) -> {  frame.showScreen(MainFrame.MENU);});
      
        northPanel.add(backButton);
        northPanel.add(Box.createHorizontalStrut(135));
        northPanel.add(textLabel);
        
        for (int i=0;i<10;i++) {
           buttons.add(new CustomButton("Level "+String.valueOf(i+1),16));          
        }
        for (CustomButton button : buttons) {
            button.setPreferredSize(new Dimension(90,90));
            button.setVerticalAlignment(SwingConstants.TOP);
            buttonsPanel.add(button);
        }
        
        centerPanel.add(buttonsPanel);
        
        add(northPanel,BorderLayout.NORTH);
        add(centerPanel,BorderLayout.CENTER);
        add(southPanel,BorderLayout.SOUTH);
        
    }

    
    
    
    
    
    
    
    
    
    
}
