package visual;

import java.awt.Panel;
import javax.swing.*;

public class BrainFrame extends JFrame {   
    ImageIcon image = new ImageIcon("icon.png");
    
    
    public BrainFrame() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600,600);
        setLocationRelativeTo(null);
        setResizable(false);
        setIconImage(image.getImage());            
        setVisible(true);

    }
        

    
    
    
    
    
}
