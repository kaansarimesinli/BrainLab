package Games;

import CustomComponents.CustomButton;
import Main.MainFrame;
import javax.swing.*;
import java.awt.*;

class GamePanel extends JPanel{
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for(int x = 150; x <= 450; x += 75) {
            g.drawLine(x, 25, x, 325);
        }
        
        for(int y = 25; y <= 325; y += 75) {
            g.drawLine(150, y, 450, y);
        }
    }
}

public class PipesPanel extends JPanel{
    private final MainFrame frame;
    
    ImageIcon icon = new ImageIcon("src/icons/backIcon.png");
    Image scaledImage = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);

    JPanel northPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
    JPanel gamePanel = new GamePanel();
    JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 45));
    
    CustomButton backButton = new CustomButton(new ImageIcon(scaledImage));
    JLabel levelLabel = new JLabel("Pipes - Level 1");
    
    JButton eraserButton = new CustomButton("Eraser");
    JButton undoButton = new CustomButton("Undo");
    JButton hintButton = new CustomButton("Hint");
    public PipesPanel(MainFrame frame) {
        this.frame = frame;

        setLayout(new BorderLayout(25, 0));
        setBackground(new Color(235, 244, 252));
        
        northPanel.setOpaque(false);
        gamePanel.setOpaque(false);
        southPanel.setOpaque(false);
        
        levelLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        
        backButton.setPreferredSize(new Dimension(60, 60));
        eraserButton.setPreferredSize(new Dimension(100, 50));
        undoButton.setPreferredSize(new Dimension(100, 50));
        hintButton.setPreferredSize(new Dimension(100, 50));

         backButton.addActionListener((e) -> {
            frame.showScreen(MainFrame.PIPES_LEVELS);
        });
         
        northPanel.add(backButton);
        northPanel.add(Box.createHorizontalStrut(105));
        northPanel.add(levelLabel);
        
        southPanel.add(eraserButton);
        southPanel.add(Box.createHorizontalStrut(40));
        southPanel.add(undoButton);
        southPanel.add(Box.createHorizontalStrut(40));
        southPanel.add(hintButton);
        
        add(northPanel, BorderLayout.NORTH);
        add(gamePanel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);
    }

    
    
    
    
}
