package visual;

import javax.swing.*;
import java.awt.*;

class GamePanel{
    
    
}

public class Mambo extends JPanel{
    ImageIcon arrowIcon = new ImageIcon("src/visual/arrow.png");
    JLabel label = new JLabel("Mambo");
    JPanel northPanel = new JPanel(new BorderLayout(150,150));
    JPanel centerPanel = new JPanel();
    JPanel southPanel = new JPanel();
    JButton eraserButton = new JButton();
    JButton undoButton = new JButton();
    JButton hintButton = new JButton();
    JButton backButton = new JButton();
    
    
    public Mambo() {
        setLayout(new BorderLayout(15,15));
        northPanel.setLayout(new BorderLayout());
        northPanel.add(label,BorderLayout.CENTER);
        northPanel.add(backButton,BorderLayout.WEST);
        //backButton.setIcon(arrowIcon);
        backButton.setMaximumSize(new Dimension(60,35));
        backButton.setHorizontalAlignment(JButton.LEFT);
        
        eraserButton.setHorizontalAlignment(JButton.LEFT);
        eraserButton.setText("Eraser");
        eraserButton.setFont(new Font("Comic Sans MS",Font.BOLD,16));
        eraserButton.setPreferredSize(new Dimension(100,40));
        undoButton.setText("Undo");
        undoButton.setFont(new Font("Comic Sans MS",Font.BOLD,16));
        undoButton.setPreferredSize(new Dimension(100,40));
        hintButton.setText("Hint");
        hintButton.setFont(new Font("Comic Sans MS",Font.BOLD,16));   
        hintButton.setPreferredSize(new Dimension(100,40));
        
        northPanel.add(backButton);
        
        add(northPanel,BorderLayout.NORTH);
    }

    
    
    
    
    
}
