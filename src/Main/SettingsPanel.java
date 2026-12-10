package Main;

import CustomComponents.CustomButton;
import java.awt.*;
import javax.swing.*;

public class SettingsPanel extends JPanel {
    MainFrame frame;
    private ImageIcon icon = new ImageIcon("src/icons/backIcon.png");
    private Image scaledImage = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
    private JPanel northPanel; 
    private JPanel buttonsPanel;

    JLabel settingsLabel = new JLabel("Settings");    
    CustomButton backButton = new CustomButton(new ImageIcon(scaledImage));  
    public SettingsPanel(MainFrame frame) {
        this.frame= frame;
        setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        setBackground(new Color(235, 244, 252));
        
        
        northPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        northPanel.setOpaque(false);
        settingsLabel.setFont(new Font("Comic Sans MS",Font.BOLD,36));
        settingsLabel.setAlignmentX(CENTER_ALIGNMENT);
        
        backButton.setMaximumSize(new Dimension(60, 60));
    backButton.addActionListener((e) -> {
       frame.showScreen(MainFrame.MENU);  
    });
    
        buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel,BoxLayout.Y_AXIS));
        buttonsPanel.setOpaque(false);
        




        
        northPanel.add(backButton);
        northPanel.add(Box.createHorizontalStrut(105));
        northPanel.add(settingsLabel);
        add(northPanel);
        
        
        
    
    }
 
    
    
    
}
