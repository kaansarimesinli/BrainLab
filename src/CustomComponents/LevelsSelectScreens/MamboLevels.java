package CustomComponents.LevelsSelectScreens;

import CustomComponents.CustomLevelsPanel;
import Main.MainFrame;

public class MamboLevels extends CustomLevelsPanel {

    public MamboLevels(MainFrame frame, String text) {
        super(frame, text);
        
        this.buttons.getFirst().addActionListener((e) -> {
            frame.showScreen(MainFrame.MAMBO);
        });
        
        
        
        
    }

}
