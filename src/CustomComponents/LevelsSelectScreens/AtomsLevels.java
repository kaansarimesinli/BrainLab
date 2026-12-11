package CustomComponents.LevelsSelectScreens;

import CustomComponents.CustomLevelsPanel;
import Main.MainFrame;

public class AtomsLevels extends CustomLevelsPanel{

    public AtomsLevels(MainFrame frame, String text) {
        super(frame, text);
        
         this.buttons.getFirst().addActionListener((e) -> {
            frame.showScreen(MainFrame.ATOMS);
        });
    }

}
