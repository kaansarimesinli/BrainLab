package visual;

import java.awt.*;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        CardLayout cards = new CardLayout();
        BrainFrame f = new BrainFrame();
        AtomsPanel atomsPanel = new AtomsPanel();
        
        f.add(atomsPanel);
    }

}
