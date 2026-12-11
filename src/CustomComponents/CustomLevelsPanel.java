package CustomComponents;

import CustomComponents.*;
import Main.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class TotalStarsLabel extends JLabel{

    
    public TotalStarsLabel(String text) {
    setText(text);  
    }
    @Override
    protected void paintComponent(Graphics g){
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
        
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 20, 20);
        
        g2.dispose();
        
        super.paintComponent(g);
        
    }
    
}

public class CustomLevelsPanel extends JPanel {
    protected final MainFrame frame;
    protected JPanel northPanel;
    protected JPanel centerPanel;
    protected JPanel southPanel;
    protected JPanel buttonsPanel;
    protected JPanel secretLevelPanel; 
    protected JLabel textLabel;
    protected ArrayList<CustomButton> buttons;    
    protected CustomButton backButton;
    protected CustomButton secretButton;
    protected ImageIcon backIcon;
    protected Image scaledImage;
    protected int currentLevel;
    protected TotalStarsLabel starsLabel;
    
    public CustomLevelsPanel(MainFrame frame,String text) {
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
        northPanel.add(Box.createHorizontalStrut(90));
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
        
     //   starsLabel = new TotalStarsLabel();
        
        secretLevelPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        secretLevelPanel.setOpaque(false);
        secretButton = new CustomButton("Infinity Level",24);
        secretButton.setPreferredSize(new Dimension(180,60));
        secretButton.setVisible(true);
        secretLevelPanel.add(secretButton);
        
        southPanel.add(secretLevelPanel);
        
        add(northPanel,BorderLayout.NORTH);
        add(centerPanel,BorderLayout.CENTER);
        add(southPanel,BorderLayout.SOUTH);
    }
    public void isComplated(int currentLevel){
        if (currentLevel>=10) {
            secretButton.setVisible(true);
            revalidate();
            repaint();
        }
    }
}
    
    
    