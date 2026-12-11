package CustomComponents.LevelsSelectScreens;

import CustomComponents.CustomLevelsPanel;
import Main.MainFrame;

public class PipesLevels extends CustomLevelsPanel{

    public PipesLevels(MainFrame frame, String text) {
        super(frame, text);
         this.buttons.getFirst().addActionListener((e) -> {
            frame.showScreen(MainFrame.PIPES);
        });
    }

}
