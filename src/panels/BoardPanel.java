package panels;

import javax.swing.*;
import java.awt.*;

public abstract class BoardPanel extends JPanel {

    private final Runnable onSolved;
    private Runnable onStateChanged;
    private boolean finished;
    private boolean eraserMode;

    protected BoardPanel(Runnable onSolved) {
        this.onSolved = onSolved;
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void setOnStateChanged(Runnable onStateChanged) {
        this.onStateChanged = onStateChanged;
    }

    protected void notifyStateChanged() {
        if (onStateChanged != null) {
            onStateChanged.run();
        }
    }

    protected boolean isFinished() {
        return finished;
    }

    public boolean isEraserMode() {
        return eraserMode;
    }

    public void setEraserMode(boolean eraserMode) {
        this.eraserMode = eraserMode;
        notifyStateChanged();
        repaint();
    }

    protected void checkSolved() {
        if (!finished && isSolved()) {
            finished = true;
            eraserMode = false;
            onSolved.run();
        }
        notifyStateChanged();
        repaint();
    }

    public abstract boolean canUndo();

    public abstract void undo();

    public abstract void hint();

    protected abstract boolean isSolved();
}
