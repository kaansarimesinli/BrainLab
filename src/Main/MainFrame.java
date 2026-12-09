package Main;

import Games.AtomsPanel;
import javax.swing.*;

public class MainFrame extends JFrame{
    ImageIcon image = new ImageIcon("src/icons/gameIcon.png");
    AtomsPanel atoms = new AtomsPanel();
    public MainFrame() {
        super("Brain Lab"); 
        add(atoms);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600,600);
        setLocationRelativeTo(null);
        setResizable(false);
        setIconImage(image.getImage());            
        setVisible(true);

    }
}
