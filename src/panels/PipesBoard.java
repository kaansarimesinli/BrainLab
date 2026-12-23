package panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayDeque;
import java.util.Random;

public class PipesBoard extends BoardPanel {

    private static final int UP = 1;
    private static final int RIGHT = 2;
    private static final int DOWN = 4;
    private static final int LEFT = 8;
    private static final int[] DIRECTIONS = {UP, RIGHT, DOWN, LEFT};

    private final int rows;
    private final int cols;
    private final char[][] types; // 'S' SOURCE, 'T' TARGET, 'P' PIPE, '.' EMPTY
    private int[][] masks;  // OPENINGS OF EVERY CELL
    private final int[][] solvedMasks;
    private final int[][] initialMasks;
    private final boolean[][] onSolutionPath;
    private final ArrayDeque<int[][]> history = new ArrayDeque<>();
    private boolean[][] filled;
    private int sourceRow;
    private int sourceCol;
    private int hintRow = -1;
    private int hintCol = -1;

    public PipesBoard(String[] map, Runnable onSolved) {
        super(onSolved);
        rows = map.length;
        cols = map[0].trim().split(" ").length;
        types = new char[rows][cols];
        masks = new int[rows][cols];
        solvedMasks = new int[rows][cols];
        initialMasks = new int[rows][cols];

        for (int r = 0; r < rows; r++) {
            String[] tokens = map[r].trim().split(" ");
            for (int c = 0; c < cols; c++) {
                types[r][c] = tokens[c].charAt(0);
                masks[r][c] = (types[r][c] == '.') ? 0 : Integer.parseInt(tokens[c].substring(1), 16);
                solvedMasks[r][c] = masks[r][c];
                if (types[r][c] == 'S') {
                    sourceRow = r;
                    sourceCol = c;
                }
            }
        }
        onSolutionPath = computeFlow(solvedMasks);
        init();
    }

    private void init() {
        scramble();
        for (int r = 0; r < rows; r++) {
            initialMasks[r] = masks[r].clone();
        }
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (isFinished()) return;

                int cs = cellSize();
                int col = Math.floorDiv(e.getX() - originX(), cs);
                int row = Math.floorDiv(e.getY() - originY(), cs);
                if (row < 0 || col < 0 || row >= rows || col >= cols || types[row][col] != 'P') return;

                if (isEraserMode()) {
                    if (masks[row][col] == initialMasks[row][col]) return;
                    pushHistory();
                    masks[row][col] = initialMasks[row][col];
                } else {
                    pushHistory();
                    // LEFT CLICK: CLOCKWISE | RIGHT CLICK: COUNTER CLOCKWISE
                    if (SwingUtilities.isRightMouseButton(e)) {
                        masks[row][col] = rotateLeft(masks[row][col]);
                    } else {
                        masks[row][col] = rotateRight(masks[row][col]);
                    }
                }
                hintRow = -1;
                hintCol = -1;
                updateWater();
                checkSolved();
            }
        });
    }

    private void pushHistory() {
        int[][] copy = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            copy[r] = masks[r].clone();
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
        masks = history.pop();
        hintRow = -1;
        hintCol = -1;
        updateWater();
        notifyStateChanged();
        repaint();
    }

    @Override
    public void hint() {
        if (isFinished()) return;
        int targetRow = -1;
        int targetCol = -1;

        // 1. PREFER A SOLUTION PIPE ADJACENT TO CURRENTLY FILLED WATER
        for (int r = 0; r < rows && targetRow == -1; r++) {
            for (int c = 0; c < cols; c++) {
                if (types[r][c] == 'P' && onSolutionPath[r][c] && masks[r][c] != solvedMasks[r][c] && touchesFilled(r, c)) {
                    targetRow = r;
                    targetCol = c;
                    break;
                }
            }
        }
        // 2. ANY REMAINING SOLUTION PIPE
        for (int r = 0; r < rows && targetRow == -1; r++) {
            for (int c = 0; c < cols; c++) {
                if (types[r][c] == 'P' && onSolutionPath[r][c] && masks[r][c] != solvedMasks[r][c]) {
                    targetRow = r;
                    targetCol = c;
                    break;
                }
            }
        }
        // 3. FALLBACK TO ANY PIPE
        for (int r = 0; r < rows && targetRow == -1; r++) {
            for (int c = 0; c < cols; c++) {
                if (types[r][c] == 'P' && masks[r][c] != solvedMasks[r][c]) {
                    targetRow = r;
                    targetCol = c;
                    break;
                }
            }
        }
        if (targetRow == -1) return;

        pushHistory();
        masks[targetRow][targetCol] = solvedMasks[targetRow][targetCol];
        hintRow = targetRow;
        hintCol = targetCol;
        updateWater();
        checkSolved();
    }

    private boolean touchesFilled(int r, int c) {
        for (int direction : DIRECTIONS) {
            if ((solvedMasks[r][c] & direction) == 0) continue;
            int nr = r + (direction == DOWN ? 1 : direction == UP ? -1 : 0);
            int nc = c + (direction == RIGHT ? 1 : direction == LEFT ? -1 : 0);
            if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && filled[nr][nc]) {
                if ((masks[nr][nc] & opposite(direction)) != 0) return true;
            }
        }
        return false;
    }

    // RANDOM ROTATIONS, BUT NEVER ALREADY SOLVED
    private void scramble() {
        Random random = new Random();
        int tries = 0;
        do {
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (types[r][c] != 'P') continue;
                    int turns = random.nextInt(4);
                    for (int i = 0; i < turns; i++) {
                        masks[r][c] = rotateRight(masks[r][c]);
                    }
                }
            }
            updateWater();
            tries++;
        } while (isSolved() && tries < 100);
    }

    private int rotateRight(int mask) {
        return ((mask << 1) | (mask >> 3)) & 15;
    }

    private int rotateLeft(int mask) {
        return ((mask >> 1) | (mask << 3)) & 15;
    }

    private int opposite(int direction) {
        return rotateRight(rotateRight(direction));
    }

    private void updateWater() {
        filled = computeFlow(masks);
    }

    private boolean[][] computeFlow(int[][] sourceMasks) {
        boolean[][] reached = new boolean[rows][cols];
        ArrayDeque<Point> queue = new ArrayDeque<>();
        queue.add(new Point(sourceCol, sourceRow));
        reached[sourceRow][sourceCol] = true;

        while (!queue.isEmpty()) {
            Point p = queue.poll();
            for (int direction : DIRECTIONS) {
                if ((sourceMasks[p.y][p.x] & direction) == 0) continue;
                int nr = p.y + (direction == DOWN ? 1 : direction == UP ? -1 : 0);
                int nc = p.x + (direction == RIGHT ? 1 : direction == LEFT ? -1 : 0);
                if (nr < 0 || nc < 0 || nr >= rows || nc >= cols || reached[nr][nc]) continue;
                if (types[nr][nc] == '.' || (sourceMasks[nr][nc] & opposite(direction)) == 0) continue;
                reached[nr][nc] = true;
                queue.add(new Point(nc, nr));
            }
        }
        return reached;
    }

    @Override
    protected boolean isSolved() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (types[r][c] == 'T' && !filled[r][c]) return false;
            }
        }
        return true;
    }

    private int cellSize() {
        return Math.max(1, Math.min(90, Math.min(getWidth() / cols, getHeight() / rows)));
    }

    private int originX() {
        return (getWidth() - cellSize() * cols) / 2;
    }

    private int originY() {
        return (getHeight() - cellSize() * rows) / 2;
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
        g.fill(new RoundRectangle2D.Double(ox - 8, oy - 8, cs * cols + 16, cs * rows + 16, 20, 20));

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int x = ox + c * cs;
                int y = oy + r * cs;
                g.setColor(new Color(30, 35, 46));
                g.fill(new RoundRectangle2D.Double(x + 2, y + 2, cs - 4, cs - 4, 12, 12));
                if (types[r][c] != '.') {
                    drawPipe(g, r, c, x, y, cs);
                }
                if (r == hintRow && c == hintCol && !isFinished()) {
                    g.setStroke(new BasicStroke(3f));
                    g.setColor(new Color(255, 214, 102));
                    g.draw(new RoundRectangle2D.Double(x + 3, y + 3, cs - 6, cs - 6, 12, 12));
                }
            }
        }

        g.dispose();
    }

    private void drawPipe(Graphics2D g, int r, int c, int x, int y, int cs) {
        double w = cs * 0.3;
        double cx = x + cs / 2.0;
        double cy = y + cs / 2.0;
        Color water = new Color(108, 140, 255);
        Color empty = new Color(74, 79, 95);

        // PIPE SHAPE
        Area pipe = new Area(new RoundRectangle2D.Double(cx - w / 2, cy - w / 2, w, w, w / 2, w / 2));
        int mask = masks[r][c];
        if ((mask & UP) != 0) pipe.add(new Area(new Rectangle2D.Double(cx - w / 2, y, w, cs / 2.0)));
        if ((mask & DOWN) != 0) pipe.add(new Area(new Rectangle2D.Double(cx - w / 2, cy, w, cs / 2.0)));
        if ((mask & LEFT) != 0) pipe.add(new Area(new Rectangle2D.Double(x, cy - w / 2, cs / 2.0, w)));
        if ((mask & RIGHT) != 0) pipe.add(new Area(new Rectangle2D.Double(cx, cy - w / 2, cs / 2.0, w)));

        g.setColor(filled[r][c] ? water : empty);
        g.fill(pipe);
        g.setStroke(new BasicStroke(2f));
        g.setColor(Color.BLACK);
        g.draw(pipe);

        // BUBBLES
        if (filled[r][c] && types[r][c] == 'P') {
            g.setColor(new Color(200, 212, 255));
            g.fill(new Ellipse2D.Double(cx - w * 0.3, cy - w * 0.25, w * 0.25, w * 0.25));
            g.fill(new Ellipse2D.Double(cx + w * 0.05, cy + w * 0.05, w * 0.18, w * 0.18));
        }

        // FLASKS
        if (types[r][c] == 'S' || types[r][c] == 'T') {
            double radius = cs * 0.34;
            Ellipse2D flask = new Ellipse2D.Double(cx - radius, cy - radius, radius * 2, radius * 2);
            if (types[r][c] == 'S' || filled[r][c]) {
                g.setColor(water);
            } else {
                g.setColor(new Color(241, 243, 248));
            }
            g.fill(flask);
            g.setColor(Color.BLACK);
            g.draw(flask);
        }
    }
}
