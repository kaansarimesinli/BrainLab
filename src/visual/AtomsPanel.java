package visual;

import javax.swing.*;
import java.awt.*;

class GamePanel extends JPanel{
    
}

public class AtomsPanel extends JPanel{
    
    JPanel northPanel = new JPanel(new BorderLayout(15, 15));
    JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 50));
    
    JButton backButton = new JButton(" ");
    JLabel levelLabel = new JLabel("Atoms - Level");
    
    JButton eraserButton = new JButton("Eraser");
    JButton undoButton = new JButton("Undo");
    JButton hintButton = new JButton("Hint");
    
    public AtomsPanel() {
        setLayout(new BorderLayout(25, 25));
        backButton.setPreferredSize(new Dimension(75, 40));
        
        levelLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        levelLabel.setAlignmentX(northPanel.getWidth() / 2);
        
        eraserButton.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        eraserButton.setPreferredSize(new Dimension(100, 50));
        
        undoButton.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        undoButton.setPreferredSize(new Dimension(100, 50));
        
        hintButton.setFont(new Font("Comic Sans MS", Font.BOLD, 16));
        hintButton.setPreferredSize(new Dimension(100, 50));
        
        northPanel.add(backButton, BorderLayout.WEST);
        northPanel.add(levelLabel, BorderLayout.CENTER);
        
        southPanel.add(eraserButton);
        southPanel.add(Box.createHorizontalStrut(40));
        southPanel.add(undoButton);
        southPanel.add(Box.createHorizontalStrut(40));
        southPanel.add(hintButton);
        
        add(northPanel, BorderLayout.NORTH);
        add(new GamePanel(), BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);
    }

    
    
}
