package panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayDeque;
import java.util.ArrayList;

public class AtomsBoard extends BoardPanel {

    private final int rows;
    private final int cols;
    private final ArrayList<Point> atoms = new ArrayList<>(); // x = column, y = row
    private final ArrayList<Integer> numbers = new ArrayList<>();
    private final ArrayList<int[]> edges = new ArrayList<>(); // {atomA, atomB}
    private int[] bonds;
    private final int[] solutionBonds;
    private final boolean[][] crossing;
    private final ArrayDeque<int[]> history = new ArrayDeque<>();
    private int selected = -1;
    private int pressed = -1;
    private int hintEdge = -1;
    private Point pressPoint;
    private Point dragPoint;

    public AtomsBoard(String[] map, Runnable onSolved) {
        this(map, null, onSolved);
    }

    public AtomsBoard(String[] map, int[][] solutionEdges, Runnable onSolved) {
        super(onSolved);
        rows = map.length;
        cols = map[0].length();

        int[][] index = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                index[r][c] = -1;
                char ch = map[r].charAt(c);
                if (Character.isDigit(ch)) {
                    index[r][c] = atoms.size();
                    atoms.add(new Point(c, r));
                    numbers.add(ch - '0');
                }
            }
        }

        // EDGES BETWEEN NEIGHBOUR ATOMS (RIGHT AND DOWN)
        for (int i = 0; i < atoms.size(); i++) {
            Point p = atoms.get(i);
            for (int c = p.x + 1; c < cols; c++) {
                if (index[p.y][c] != -1) {
                    edges.add(new int[]{i, index[p.y][c]});
                    break;
                }
            }
            for (int r = p.y + 1; r < rows; r++) {
                if (index[r][p.x] != -1) {
                    edges.add(new int[]{i, index[r][p.x]});
                    break;
                }
            }
        }

        bonds = new int[edges.size()];
        crossing = new boolean[edges.size()][edges.size()];
        for (int e = 0; e < edges.size(); e++) {
            for (int f = 0; f < edges.size(); f++) {
                crossing[e][f] = crosses(e, f);
            }
        }

        if (solutionEdges != null) {
            solutionBonds = new int[edges.size()];
            for (int[] item : solutionEdges) {
                int a = index[item[0]][item[1]];
                int b = index[item[2]][item[3]];
                int e = findEdge(a, b);
                if (e != -1) solutionBonds[e] = item[4];
            }
        } else {
            solutionBonds = null;
        }
        init();
    }

    private void init() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (isFinished()) return;
                pressed = atomAt(e.getPoint());
                pressPoint = e.getPoint();
                dragPoint = null;
                if (pressed == -1) {
                    selected = -1;
                    if (isEraserMode()) {
                        int edge = activeEdgeAt(e.getPoint());
                        if (edge != -1) changeBond(edge, 0);
                    }
                }
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (isFinished() || pressed == -1) {
                    pressed = -1;
                    dragPoint = null;
                    repaint();
                    return;
                }
                int released = atomAt(e.getPoint());
                if (released != -1 && released != pressed) {
                    // DRAG FROM ONE ATOM TO ANOTHER
                    connect(pressed, released);
                    selected = -1;
                } else if (released == pressed) {
                    // CLICK ONE ATOM, THEN ANOTHER
                    if (selected == -1) {
                        selected = pressed;
                    } else if (selected == pressed) {
                        selected = -1;
                    } else {
                        connect(selected, pressed);
                        selected = -1;
                    }
                } else {
                    // DRAG TOWARDS A DIRECTION
                    int dx = e.getX() - pressPoint.x;
                    int dy = e.getY() - pressPoint.y;
                    if (Math.max(Math.abs(dx), Math.abs(dy)) > cellSize() / 2) {
                        int stepX = Math.abs(dx) >= Math.abs(dy) ? Integer.signum(dx) : 0;
                        int stepY = Math.abs(dx) >= Math.abs(dy) ? 0 : Integer.signum(dy);
                        int edge = edgeInDirection(pressed, stepX, stepY);
                        if (edge != -1) applyInteraction(edge);
                    }
                    selected = -1;
                }
                pressed = -1;
                dragPoint = null;
                repaint();
            }
        });

        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (pressed != -1) {
                    dragPoint = e.getPoint();
                    repaint();
                }
            }
        });
    }

    private int findEdge(int a, int b) {
        for (int e = 0; e < edges.size(); e++) {
            int[] edge = edges.get(e);
            if ((edge[0] == a && edge[1] == b) || (edge[0] == b && edge[1] == a)) {
                return e;
            }
        }
        return -1;
    }

    private int activeEdgeAt(Point point) {
        double maxDist = cellSize() * 0.35;
        for (int e = 0; e < edges.size(); e++) {
            if (bonds[e] == 0) continue;
            Point p1 = center(edges.get(e)[0]);
            Point p2 = center(edges.get(e)[1]);
            if (Line2D.ptSegDist(p1.x, p1.y, p2.x, p2.y, point.x, point.y) <= maxDist) {
                return e;
            }
        }
        return -1;
    }

    private boolean crosses(int e, int f) {
        Point a1 = atoms.get(edges.get(e)[0]);
        Point a2 = atoms.get(edges.get(e)[1]);
        Point b1 = atoms.get(edges.get(f)[0]);
        Point b2 = atoms.get(edges.get(f)[1]);
        boolean eHorizontal = a1.y == a2.y;
        boolean fHorizontal = b1.y == b2.y;
        if (eHorizontal == fHorizontal) return false;
        if (!eHorizontal) {
            return crosses(f, e);
        }
        // e IS HORIZONTAL, f IS VERTICAL
        int row = a1.y;
        int col = b1.x;
        return Math.min(a1.x, a2.x) < col && col < Math.max(a1.x, a2.x)
                && Math.min(b1.y, b2.y) < row && row < Math.max(b1.y, b2.y);
    }

    private void connect(int a, int b) {
        int e = findEdge(a, b);
        if (e != -1) applyInteraction(e);
    }

    private int edgeInDirection(int atom, int stepX, int stepY) {
        Point p = atoms.get(atom);
        for (int e = 0; e < edges.size(); e++) {
            int[] edge = edges.get(e);
            if (edge[0] != atom && edge[1] != atom) continue;
            Point o = atoms.get(edge[0] == atom ? edge[1] : edge[0]);
            if (Integer.signum(o.x - p.x) == stepX && Integer.signum(o.y - p.y) == stepY) return e;
        }
        return -1;
    }

    private void applyInteraction(int e) {
        if (isEraserMode()) {
            if (bonds[e] > 0) changeBond(e, 0);
        } else {
            toggle(e);
        }
    }

    // 0 -> 1 -> 2 -> 0 BONDS
    private void toggle(int e) {
        if (bonds[e] == 0 && hasCrossingBond(e)) return; // BONDS CAN'T CROSS
        changeBond(e, (bonds[e] + 1) % 3);
    }

    private boolean hasCrossingBond(int e) {
        for (int f = 0; f < edges.size(); f++) {
            if (crossing[e][f] && bonds[f] > 0) return true;
        }
        return false;
    }

    private void changeBond(int e, int value) {
        if (bonds[e] == value) return;
        history.push(bonds.clone());
        bonds[e] = value;
        hintEdge = -1;
        checkSolved();
    }

    @Override
    public boolean canUndo() {
        return !isFinished() && !history.isEmpty();
    }

    @Override
    public void undo() {
        if (!canUndo()) return;
        bonds = history.pop();
        selected = -1;
        hintEdge = -1;
        notifyStateChanged();
        repaint();
    }

    @Override
    public void hint() {
        if (isFinished() || solutionBonds == null) return;
        int chosen = -1;

        // 1. REMOVE WRONG BONDS OR FIX MISMATCHES THAT DO NOT CROSS EXISTING BONDS
        for (int e = 0; e < edges.size(); e++) {
            if (bonds[e] != solutionBonds[e] && (solutionBonds[e] == 0 || !hasCrossingBond(e))) {
                if (bonds[e] > solutionBonds[e]) {
                    chosen = e;
                    break;
                }
                if (chosen == -1) chosen = e;
            }
        }
        if (chosen == -1) return;

        history.push(bonds.clone());
        bonds[chosen] = solutionBonds[chosen];
        hintEdge = chosen;
        selected = -1;
        checkSolved();
    }

    private int degree(int atom) {
        int sum = 0;
        for (int e = 0; e < edges.size(); e++) {
            if (edges.get(e)[0] == atom || edges.get(e)[1] == atom) sum += bonds[e];
        }
        return sum;
    }

    @Override
    protected boolean isSolved() {
        for (int i = 0; i < atoms.size(); i++) {
            if (degree(i) != numbers.get(i)) return false;
        }
        // ALL ATOMS MUST BE CONNECTED
        boolean[] visited = new boolean[atoms.size()];
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        visited[0] = true;
        int count = 1;
        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (int e = 0; e < edges.size(); e++) {
                if (bonds[e] == 0) continue;
                int[] edge = edges.get(e);
                int next = -1;
                if (edge[0] == current) next = edge[1];
                if (edge[1] == current) next = edge[0];
                if (next != -1 && !visited[next]) {
                    visited[next] = true;
                    count++;
                    queue.add(next);
                }
            }
        }
        return count == atoms.size();
    }

    private int cellSize() {
        return Math.max(1, Math.min(80, Math.min(getWidth() / cols, getHeight() / rows)));
    }

    private int originX() {
        return (getWidth() - cellSize() * cols) / 2;
    }

    private int originY() {
        return (getHeight() - cellSize() * rows) / 2;
    }

    private Point center(int atom) {
        int cs = cellSize();
        Point p = atoms.get(atom);
        return new Point(originX() + p.x * cs + cs / 2, originY() + p.y * cs + cs / 2);
    }

    private int atomAt(Point point) {
        double radius = cellSize() * 0.42;
        for (int i = 0; i < atoms.size(); i++) {
            if (center(i).distance(point) <= radius) return i;
        }
        return -1;
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int cs = cellSize();
        int ox = originX();
        int oy = originY();

        // BOARD
        g.setColor(isFinished() ? new Color(67, 160, 71) : new Color(37, 44, 58));
        g.fill(new RoundRectangle2D.Double(ox - 8, oy - 8, cs * cols + 16, cs * rows + 16, 20, 20));
        g.setColor(new Color(30, 35, 46));
        g.fill(new RoundRectangle2D.Double(ox - 2, oy - 2, cs * cols + 4, cs * rows + 4, 16, 16));

        // GRID DOTS
        g.setColor(new Color(60, 68, 86));
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                g.fill(new Ellipse2D.Double(ox + c * cs + cs / 2.0 - 2, oy + r * cs + cs / 2.0 - 2, 4, 4));
            }
        }

        // HINT HIGHLIGHT ON EDGE
        if (hintEdge != -1 && !isFinished()) {
            Point p1 = center(edges.get(hintEdge)[0]);
            Point p2 = center(edges.get(hintEdge)[1]);
            g.setStroke(new BasicStroke(12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(new Color(255, 214, 102, 120));
            g.draw(new Line2D.Double(p1, p2));
        }

        // BONDS
        g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(new Color(241, 243, 248));
        for (int e = 0; e < edges.size(); e++) {
            if (bonds[e] == 0) continue;
            Point p1 = center(edges.get(e)[0]);
            Point p2 = center(edges.get(e)[1]);
            if (bonds[e] == 1) {
                g.draw(new Line2D.Double(p1, p2));
            } else {
                int offX = (p1.y == p2.y) ? 0 : 5;
                int offY = (p1.y == p2.y) ? 5 : 0;
                g.draw(new Line2D.Double(p1.x - offX, p1.y - offY, p2.x - offX, p2.y - offY));
                g.draw(new Line2D.Double(p1.x + offX, p1.y + offY, p2.x + offX, p2.y + offY));
            }
        }

        // DRAG PREVIEW
        if (pressed != -1 && dragPoint != null) {
            Point p = center(pressed);
            g.setColor(isEraserMode() ? new Color(211, 107, 107, 130) : new Color(241, 243, 248, 90));
            g.draw(new Line2D.Double(p, dragPoint));
        }

        // ATOMS
        double radius = cs * 0.38;
        g.setFont(new Font("Comic Sans MS", Font.BOLD, Math.max(10, (int) (cs * 0.42))));
        FontMetrics fm = g.getFontMetrics();
        for (int i = 0; i < atoms.size(); i++) {
            Point p = center(i);
            int degree = degree(i);
            int number = numbers.get(i);
            if (degree == number) {
                g.setColor(new Color(67, 160, 71));
            } else if (degree > number) {
                g.setColor(new Color(211, 107, 107));
            } else {
                g.setColor(new Color(108, 140, 255));
            }
            Ellipse2D atom = new Ellipse2D.Double(p.x - radius, p.y - radius, radius * 2, radius * 2);
            g.fill(atom);
            g.setStroke(new BasicStroke(2f));
            g.setColor(Color.BLACK);
            g.draw(atom);

            if (i == selected || i == pressed) {
                g.setStroke(new BasicStroke(4f));
                g.setColor(new Color(255, 214, 102));
                g.draw(new Ellipse2D.Double(p.x - radius - 5, p.y - radius - 5, radius * 2 + 10, radius * 2 + 10));
            }

            String text = String.valueOf(number);
            g.setColor(Color.BLACK);
            g.drawString(text, p.x - fm.stringWidth(text) / 2, p.y + (fm.getAscent() - fm.getDescent()) / 2);
        }

        g.dispose();
    }
}
