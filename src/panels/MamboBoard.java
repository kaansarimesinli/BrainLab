package panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayDeque;

public class MamboBoard extends BoardPanel {

    private static final int EMPTY = 0;
    private static final int CIRCLE = 1;
    private static final int SQUARE = 2;

    private final int size;
    private int[][] cells;
    private final int[][] solution;
    private final boolean[][] locked;
    private final char[][] hSigns; // BETWEEN (r, c) AND (r, c + 1)
    private final char[][] vSigns; // BETWEEN (r, c) AND (r + 1, c)
    private final ArrayDeque<int[][]> history = new ArrayDeque<>();
    private boolean[][] errors;
    private boolean[][] hErrors;
    private boolean[][] vErrors;
    private int hintRow = -1;
    private int hintCol = -1;

    public MamboBoard(String[] rows, Runnable onSolved) {
        this(rows, null, onSolved);
    }

    public MamboBoard(String[] rows, String[] solutionRows, Runnable onSolved) {
        super(onSolved);
        size = (rows.length + 1) / 2;
        cells = new int[size][size];
        locked = new boolean[size][size];
        hSigns = new char[size][size - 1];
        vSigns = new char[size - 1][size];

        if (solutionRows != null) {
            solution = new int[size][size];
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    solution[r][c] = (solutionRows[r].charAt(c) == 'C') ? CIRCLE : SQUARE;
                }
            }
        } else {
            solution = null;
        }

        for (int r = 0; r < rows.length; r++) {
            for (int c = 0; c < rows[r].length(); c++) {
                char ch = rows[r].charAt(c);
                if (r % 2 == 0 && c % 2 == 0) {
                    if (ch == 'C' || ch == 'S') {
                        cells[r / 2][c / 2] = (ch == 'C') ? CIRCLE : SQUARE;
                        locked[r / 2][c / 2] = true;
                    }
                } else if (r % 2 == 0) {
                    hSigns[r / 2][c / 2] = ch;
                } else if (c % 2 == 0) {
                    vSigns[r / 2][c / 2] = ch;
                }
            }
        }
        init();
    }

    private void init() {
        updateErrors();
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (isFinished()) return;

                int cs = cellSize();
                int col = Math.floorDiv(e.getX() - originX(), cs);
                int row = Math.floorDiv(e.getY() - originY(), cs);
                if (row < 0 || col < 0 || row >= size || col >= size || locked[row][col]) return;

                if (isEraserMode()) {
                    if (cells[row][col] == EMPTY) return;
                    pushHistory();
                    cells[row][col] = EMPTY;
                } else {
                    pushHistory();
                    // LEFT CLICK: EMPTY -> CIRCLE -> SQUARE | RIGHT CLICK: REVERSE
                    if (SwingUtilities.isRightMouseButton(e)) {
                        cells[row][col] = (cells[row][col] + 2) % 3;
                    } else {
                        cells[row][col] = (cells[row][col] + 1) % 3;
                    }
                }
                hintRow = -1;
                hintCol = -1;
                updateErrors();
                checkSolved();
            }
        });
    }

    private void pushHistory() {
        int[][] copy = new int[size][size];
        for (int r = 0; r < size; r++) {
            copy[r] = cells[r].clone();
        }
        history.push(copy);
    }

    @Override
    public boolean canUndo() {
        return !isFinished() && !history.isEmpty();
    }

    @Override
    public void undo() {
        if (!canUndo()) return;
        cells = history.pop();
        hintRow = -1;
        hintCol = -1;
        updateErrors();
        notifyStateChanged();
        repaint();
    }

    @Override
    public void hint() {
        if (isFinished() || solution == null) return;
        int targetRow = -1;
        int targetCol = -1;

        // 1. FIX AN INCORRECT CELL WITH AN ERROR
        for (int r = 0; r < size && targetRow == -1; r++) {
            for (int c = 0; c < size; c++) {
                if (!locked[r][c] && errors[r][c] && cells[r][c] != solution[r][c]) {
                    targetRow = r;
                    targetCol = c;
                    break;
                }
            }
        }
        // 2. FILL AN EMPTY CELL
        for (int r = 0; r < size && targetRow == -1; r++) {
            for (int c = 0; c < size; c++) {
                if (!locked[r][c] && cells[r][c] == EMPTY) {
                    targetRow = r;
                    targetCol = c;
                    break;
                }
            }
        }
        // 3. FIX ANY REMAINING MISMATCHED CELL
        for (int r = 0; r < size && targetRow == -1; r++) {
            for (int c = 0; c < size; c++) {
                if (!locked[r][c] && cells[r][c] != solution[r][c]) {
                    targetRow = r;
                    targetCol = c;
                    break;
                }
            }
        }
        if (targetRow == -1) return;

        pushHistory();
        cells[targetRow][targetCol] = solution[targetRow][targetCol];
        hintRow = targetRow;
        hintCol = targetCol;
        updateErrors();
        checkSolved();
    }

    private void updateErrors() {
        errors = new boolean[size][size];
        hErrors = new boolean[size][size - 1];
        vErrors = new boolean[size - 1][size];
        int half = size / 2;

        for (int i = 0; i < size; i++) {
            int[] rowCount = new int[3];
            int[] colCount = new int[3];
            for (int j = 0; j < size; j++) {
                rowCount[cells[i][j]]++;
                colCount[cells[j][i]]++;
            }
            for (int j = 0; j < size; j++) {
                // MORE THAN HALF OF THE SAME SHAPE
                if (cells[i][j] != EMPTY && rowCount[cells[i][j]] > half) errors[i][j] = true;
                if (cells[j][i] != EMPTY && colCount[cells[j][i]] > half) errors[j][i] = true;
                // THREE SAME SHAPES SIDE BY SIDE
                if (j + 2 < size) {
                    if (cells[i][j] != EMPTY && cells[i][j] == cells[i][j + 1] && cells[i][j] == cells[i][j + 2]) {
                        errors[i][j] = errors[i][j + 1] = errors[i][j + 2] = true;
                    }
                    if (cells[j][i] != EMPTY && cells[j][i] == cells[j + 1][i] && cells[j][i] == cells[j + 2][i]) {
                        errors[j][i] = errors[j + 1][i] = errors[j + 2][i] = true;
                    }
                }
            }
        }

        // SIGNS
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size - 1; c++) {
                if (signBroken(hSigns[r][c], cells[r][c], cells[r][c + 1])) {
                    hErrors[r][c] = errors[r][c] = errors[r][c + 1] = true;
                }
            }
        }
        for (int r = 0; r < size - 1; r++) {
            for (int c = 0; c < size; c++) {
                if (signBroken(vSigns[r][c], cells[r][c], cells[r + 1][c])) {
                    vErrors[r][c] = errors[r][c] = errors[r + 1][c] = true;
                }
            }
        }
    }

    private boolean signBroken(char sign, int a, int b) {
        if (a == EMPTY || b == EMPTY) return false;
        if (sign == '=') return a != b;
        if (sign == 'x') return a == b;
        return false;
    }

    @Override
    protected boolean isSolved() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (cells[r][c] == EMPTY || errors[r][c]) return false;
            }
        }
        return true;
    }

    private int cellSize() {
        return Math.max(1, Math.min(90, Math.min(getWidth(), getHeight()) / size));
    }

    private int originX() {
        return (getWidth() - cellSize() * size) / 2;
    }

    private int originY() {
        return (getHeight() - cellSize() * size) / 2;
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int cs = cellSize();
        int ox = originX();
        int oy = originY();

        // BOARD
        g.setColor(isFinished() ? new Color(67, 160, 71) : new Color(37, 44, 58));
        g.fill(new RoundRectangle2D.Double(ox - 8, oy - 8, cs * size + 16, cs * size + 16, 20, 20));

        // CELLS
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int x = ox + c * cs;
                int y = oy + r * cs;
                g.setColor(locked[r][c] ? new Color(52, 60, 78) : new Color(30, 35, 46));
                g.fill(new RoundRectangle2D.Double(x + 3, y + 3, cs - 6, cs - 6, 12, 12));
                if (errors[r][c]) {
                    g.setColor(new Color(211, 107, 107, 110));
                    g.fill(new RoundRectangle2D.Double(x + 3, y + 3, cs - 6, cs - 6, 12, 12));
                }
                drawShape(g, cells[r][c], x, y, cs);
                if (r == hintRow && c == hintCol && !isFinished()) {
                    g.setStroke(new BasicStroke(3f));
                    g.setColor(new Color(255, 214, 102));
                    g.draw(new RoundRectangle2D.Double(x + 4, y + 4, cs - 8, cs - 8, 12, 12));
                }
            }
        }

        // SIGNS
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size - 1; c++) {
                drawSign(g, hSigns[r][c], ox + (c + 1) * cs, oy + r * cs + cs / 2, cs, hErrors[r][c]);
            }
        }
        for (int r = 0; r < size - 1; r++) {
            for (int c = 0; c < size; c++) {
                drawSign(g, vSigns[r][c], ox + c * cs + cs / 2, oy + (r + 1) * cs, cs, vErrors[r][c]);
            }
        }

        g.dispose();
    }

    private void drawShape(Graphics2D g, int shape, int x, int y, int cs) {
        if (shape == EMPTY) return;
        int pad = cs / 5;
        int s = cs - pad * 2;
        g.setStroke(new BasicStroke(2f));
        if (shape == CIRCLE) {
            Ellipse2D circle = new Ellipse2D.Double(x + pad, y + pad, s, s);
            g.setColor(new Color(108, 140, 255));
            g.fill(circle);
            g.setColor(Color.BLACK);
            g.draw(circle);
        } else {
            Rectangle square = new Rectangle(x + pad + 2, y + pad + 2, s - 4, s - 4);
            g.setColor(new Color(67, 160, 71));
            g.fill(square);
            g.setColor(Color.BLACK);
            g.draw(square);
        }
    }

    private void drawSign(Graphics2D g, char sign, int cx, int cy, int cs, boolean error) {
        if (sign != '=' && sign != 'x') return;
        int r = Math.max(8, cs / 6);
        g.setColor(new Color(23, 26, 33));
        g.fill(new Ellipse2D.Double(cx - r, cy - r, r * 2, r * 2));
        g.setColor(error ? new Color(211, 107, 107) : new Color(241, 243, 248));
        g.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        double d = r * 0.5;
        if (sign == '=') {
            g.draw(new Line2D.Double(cx - d, cy - d / 2, cx + d, cy - d / 2));
            g.draw(new Line2D.Double(cx - d, cy + d / 2, cx + d, cy + d / 2));
        } else {
            g.draw(new Line2D.Double(cx - d, cy - d, cx + d, cy + d));
            g.draw(new Line2D.Double(cx - d, cy + d, cx + d, cy - d));
        }
    }
}
