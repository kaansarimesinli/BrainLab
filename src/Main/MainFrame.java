package Main;

import javax.swing.*;

public class MainFrame extends JFrame{
    ImageIcon image = new ImageIcon("src/icons/gameIcon.png");
    
    public MainFrame() {
        super("Brain Lab");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600,600);
        setLocationRelativeTo(null);
        setResizable(false);
        setIconImage(image.getImage());            
        setVisible(true);

    }
}
