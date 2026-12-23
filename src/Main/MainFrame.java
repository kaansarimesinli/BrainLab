package main;

import javax.swing.*;
import java.awt.*;

import components.AudioManager;
import panels.*;

public class MainFrame extends JFrame{

    public MainFrame() {
        setUndecorated(true);
        setBackground(new Color(0, 0, 0, 0));
        setIconImage(new ImageIcon("src/resources/icons/gameImageIcon.png").getImage());

        add(new MainPanel());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 800);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }
}
