package visual;

import java.awt.*;
import javax.swing.*;

public class BrainFrame extends JFrame {   
    private ImageIcon image = new ImageIcon("icon.png");
    CardLayout cards = new CardLayout();
    Mambo mamboPanel = new Mambo();
    
    
    public BrainFrame() {
        setLayout(new BorderLayout());
        add(mamboPanel);
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600,600);
        setLocationRelativeTo(null);
        setResizable(false);
        setIconImage(image.getImage());            
        setVisible(true);

    }
        

    
    
    
    
    
}
