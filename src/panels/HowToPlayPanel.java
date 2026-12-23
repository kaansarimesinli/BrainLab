package panels;

import components.Button;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

public class HowToPlayPanel extends JPanel {

    private static final int DURATION_MS = 8000;
    private static final int TICK_MS = 33;

    private final String gameName;
    private final Runnable onComplete;
    private final JLabel statusLabel = new JLabel("Watch the video to unlock OK", JLabel.CENTER);
    private final Button okButton = new Button("OK (8s)", 24);
    private final VideoCanvas videoCanvas = new VideoCanvas();
    private final Timer videoTimer = new Timer(TICK_MS, e -> onTick());
    private int elapsedMs;
    private boolean unlocked;

    public HowToPlayPanel(String gameName, Runnable onComplete) {
        this.gameName = gameName;
        this.onComplete = onComplete;
        init();
    }

    private void init() {
        setLayout(new BorderLayout(0, 12));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(4, 30, 4, 30));

        statusLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        statusLabel.setForeground(new Color(140, 146, 165));

        JPanel southPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 4));
        southPanel.setOpaque(false);

        okButton.setPreferredSize(new Dimension(200, 52));
        okButton.setBg(new Color(52, 58, 72));
        okButton.setEnabled(false);
        okButton.addActionListener(e -> {
            if (!unlocked) return;
            stop();
            onComplete.run();
        });
        southPanel.add(okButton);

        add(statusLabel, BorderLayout.NORTH);
        add(videoCanvas, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);
    }

    public void start() {
        elapsedMs = 0;
        unlocked = false;
        okButton.setEnabled(false);
        okButton.setBg(new Color(52, 58, 72));
        okButton.setText("OK (" + (DURATION_MS / 1000) + "s)");
        statusLabel.setText("Watch the video to unlock OK");
        statusLabel.setForeground(new Color(140, 146, 165));
        videoTimer.restart();
        repaint();
    }

    public void stop() {
        videoTimer.stop();
    }

    public boolean isUnlocked() {
        return unlocked;
    }

    // PACKAGE-TESTABLE ADVANCE FOR ANIMATION LOOPING
    void advance(int deltaMs) {
        elapsedMs += deltaMs;
        if (elapsedMs >= DURATION_MS) {
            if (!unlocked) {
                unlocked = true;
                okButton.setEnabled(true);
                okButton.setBg(new Color(67, 160, 71));
                okButton.setText("OK");
                statusLabel.setText("Video completed! Press OK to start (looping)");
                statusLabel.setForeground(new Color(67, 160, 71));
            }
            elapsedMs %= DURATION_MS;
        } else if (!unlocked) {
            int rem = (DURATION_MS - elapsedMs + 999) / 1000;
            okButton.setText("OK (" + rem + "s)");
        }
        videoCanvas.repaint();
    }

    private void onTick() {
        advance(TICK_MS);
    }

    private class VideoCanvas extends JComponent {
        @Override
        protected void paintComponent(Graphics g0) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            if (w <= 0 || h <= 0) {
                g.dispose();
                return;
            }

            // VIDEO PLAYER FRAME
            g.setColor(new Color(37, 44, 58));
            g.fill(new RoundRectangle2D.Double(0, 0, w, h, 22, 22));
            g.setColor(new Color(18, 20, 26));
            g.fill(new RoundRectangle2D.Double(6, 6, w - 12, h - 12, 18, 18));

            double t = (double) elapsedMs / DURATION_MS; // 0.0 -> 1.0
            int hudH = 44;
            int stageH = Math.max(40, h - hudH - 18);

            if ("mambo".equals(gameName)) {
                drawMamboDemo(g, 16, 14, w - 32, stageH, t);
            } else if ("atoms".equals(gameName)) {
                drawAtomsDemo(g, 16, 14, w - 32, stageH, t);
            } else {
                drawPipesDemo(g, 16, 14, w - 32, stageH, t);
            }

            // PROGRESS BAR HUD
            int barX = 24;
            int barY = h - 32;
            int barW = w - 48;
            g.setColor(new Color(45, 52, 68));
            g.fill(new RoundRectangle2D.Double(barX, barY, barW, 8, 8, 8));
            g.setColor(unlocked ? new Color(67, 160, 71) : new Color(108, 140, 255));
            g.fill(new RoundRectangle2D.Double(barX, barY, Math.max(8, barW * t), 8, 8, 8));

            g.setFont(new Font("Comic Sans MS", Font.BOLD, 13));
            g.setColor(new Color(180, 186, 205));
            String timeStr = String.format("00:%02d / 00:%02d", elapsedMs / 1000, DURATION_MS / 1000);
            g.drawString(timeStr, barX, barY + 23);

            String loopText = unlocked ? "Looping  |  Ready" : "Playing tutorial...";
            FontMetrics fm = g.getFontMetrics();
            g.drawString(loopText, barX + barW - fm.stringWidth(loopText), barY + 23);

            g.dispose();
        }
    }

    private void drawMamboDemo(Graphics2D g, int x, int y, int w, int h, double t) {
        int captionH = 42;
        int cs = Math.max(24, Math.min(72, Math.min(w - 40, h - captionH - 20) / 4));
        int ox = x + (w - cs * 4) / 2;
        int oy = y + (h - captionH - cs * 4) / 2;

        // SOLUTION: C S C S / S C S C / C C S S / S S C C
        int[][] board = new int[4][4];
        boolean[][] locked = new boolean[4][4];
        board[0][0] = 1; locked[0][0] = true;
        board[1][2] = 2; locked[1][2] = true;
        board[2][1] = 1; locked[2][1] = true;
        board[3][3] = 1; locked[3][3] = true;

        // STEPWISE REVEAL
        String caption = "1. Fill each row & column with 2 circles and 2 squares";
        Point cursor = new Point(ox + cs / 2, oy + cs / 2);
        boolean errorCell = false;
        boolean solved = false;

        if (t >= 0.10) {
            board[0][1] = 2; // = or x example
            cursor = lerpPoint(ox + cs / 2, oy + cs / 2, ox + cs + cs / 2, oy + cs / 2, (t - 0.10) / 0.12);
        }
        if (t >= 0.22) {
            board[2][0] = 1; // '=' with (2,1)
            caption = "2. '=' means same shape, 'x' means different shape";
            cursor = lerpPoint(ox + cs + cs / 2, oy + cs / 2, ox + cs / 2, oy + 2 * cs + cs / 2, (t - 0.22) / 0.14);
        }
        if (t >= 0.36 && t < 0.52) {
            board[2][2] = 1; // 3 circles in a row -> error!
            errorCell = true;
            caption = "3. Never place 3 identical shapes in a row!";
            cursor = new Point(ox + 2 * cs + cs / 2, oy + 2 * cs + cs / 2);
        } else if (t >= 0.52) {
            board[2][2] = 2; // corrected to square
            caption = "4. Right-click or click again to fix, then complete!";
            cursor = new Point(ox + 2 * cs + cs / 2, oy + 2 * cs + cs / 2);
        }
        if (t >= 0.62) { board[0][2] = 1; board[0][3] = 2; board[1][0] = 2; board[1][1] = 1; board[1][3] = 1; }
        if (t >= 0.75) {
            board[2][3] = 2; board[3][0] = 2; board[3][1] = 2; board[3][2] = 1;
            solved = true;
            caption = "Solved! All rows & columns balanced.";
            cursor = new Point(ox + 3 * cs + cs / 2, oy + 2 * cs + cs / 2);
        }

        // BOARD FRAME
        g.setColor(solved ? new Color(67, 160, 71) : new Color(37, 44, 58));
        g.fill(new RoundRectangle2D.Double(ox - 8, oy - 8, cs * 4 + 16, cs * 4 + 16, 16, 16));

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                int cx = ox + c * cs;
                int cy = oy + r * cs;
                g.setColor(locked[r][c] ? new Color(52, 60, 78) : new Color(30, 35, 46));
                g.fill(new RoundRectangle2D.Double(cx + 3, cy + 3, cs - 6, cs - 6, 10, 10));
                if (errorCell && r == 2 && c <= 2) {
                    g.setColor(new Color(211, 107, 107, 130));
                    g.fill(new RoundRectangle2D.Double(cx + 3, cy + 3, cs - 6, cs - 6, 10, 10));
                }
                int v = board[r][c];
                if (v != 0) {
                    int pad = cs / 5;
                    int s = cs - pad * 2;
                    g.setStroke(new BasicStroke(2f));
                    if (v == 1) {
                        Ellipse2D circle = new Ellipse2D.Double(cx + pad, cy + pad, s, s);
                        g.setColor(new Color(108, 140, 255));
                        g.fill(circle);
                        g.setColor(Color.BLACK);
                        g.draw(circle);
                    } else {
                        Rectangle2D sq = new Rectangle2D.Double(cx + pad + 2, cy + pad + 2, s - 4, s - 4);
                        g.setColor(new Color(67, 160, 71));
                        g.fill(sq);
                        g.setColor(Color.BLACK);
                        g.draw(sq);
                    }
                }
            }
        }

        // SAMPLE SIGNS: '=' between (2,0)-(2,1), 'x' between (0,0)-(0,1)
        drawMiniSign(g, 'x', ox + cs, oy + cs / 2, cs, false);
        drawMiniSign(g, '=', ox + cs, oy + 2 * cs + cs / 2, cs, false);

        drawCursor(g, cursor.x, cursor.y, t);
        drawCaption(g, caption, x + w / 2, y + h - 14);
    }

    private void drawAtomsDemo(Graphics2D g, int x, int y, int w, int h, double t) {
        int captionH = 42;
        int cs = Math.max(24, Math.min(76, Math.min(w - 40, h - captionH - 20) / 4));
        int ox = x + (w - cs * 4) / 2;
        int oy = y + (h - captionH - cs * 4) / 2;

        // 4 atoms: (0,0)=2, (0,2)=3, (2,2)=2, (2,0)=1
        Point[] pts = {
                new Point(ox + cs / 2, oy + cs / 2),
                new Point(ox + 2 * cs + cs / 2, oy + cs / 2),
                new Point(ox + 2 * cs + cs / 2, oy + 2 * cs + cs / 2),
                new Point(ox + cs / 2, oy + 2 * cs + cs / 2)
        };
        int[] nums = {2, 3, 2, 1};
        int b01 = (t >= 0.30) ? 2 : (t >= 0.14 ? 1 : 0);
        int b12 = (t >= 0.54) ? 1 : 0;
        int b23 = (t >= 0.72) ? 1 : 0;
        boolean solved = t >= 0.72;

        g.setColor(solved ? new Color(67, 160, 71) : new Color(37, 44, 58));
        g.fill(new RoundRectangle2D.Double(ox - 8, oy - 8, cs * 4 + 16, cs * 4 + 16, 16, 16));
        g.setColor(new Color(30, 35, 46));
        g.fill(new RoundRectangle2D.Double(ox - 2, oy - 2, cs * 4 + 4, cs * 4 + 4, 14, 14));

        // DOTS
        g.setColor(new Color(60, 68, 86));
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                g.fill(new Ellipse2D.Double(ox + c * cs + cs / 2.0 - 2, oy + r * cs + cs / 2.0 - 2, 4, 4));
            }
        }

        // BONDS
        g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(new Color(241, 243, 248));
        if (b01 == 1) {
            g.draw(new Line2D.Double(pts[0], pts[1]));
        } else if (b01 == 2) {
            g.draw(new Line2D.Double(pts[0].x, pts[0].y - 5, pts[1].x, pts[1].y - 5));
            g.draw(new Line2D.Double(pts[0].x, pts[0].y + 5, pts[1].x, pts[1].y + 5));
        }
        if (b12 == 1) g.draw(new Line2D.Double(pts[1], pts[2]));
        if (b23 == 1) g.draw(new Line2D.Double(pts[2], pts[3]));

        int[] deg = {b01, b01 + b12, b12 + b23, b23};
        double rad = cs * 0.36;
        g.setFont(new Font("Comic Sans MS", Font.BOLD, Math.max(12, (int) (cs * 0.4))));
        FontMetrics fm = g.getFontMetrics();
        for (int i = 0; i < 4; i++) {
            g.setColor(deg[i] == nums[i] ? new Color(67, 160, 71) : new Color(108, 140, 255));
            Ellipse2D atom = new Ellipse2D.Double(pts[i].x - rad, pts[i].y - rad, rad * 2, rad * 2);
            g.fill(atom);
            g.setStroke(new BasicStroke(2f));
            g.setColor(Color.BLACK);
            g.draw(atom);
            String s = String.valueOf(nums[i]);
            g.drawString(s, pts[i].x - fm.stringWidth(s) / 2, pts[i].y + (fm.getAscent() - fm.getDescent()) / 2);
        }

        Point cursor;
        String caption;
        if (t < 0.30) {
            cursor = lerpPoint(pts[0].x, pts[0].y, pts[1].x, pts[1].y, t / 0.30);
            caption = "1. Click or drag between atoms to add 1 or 2 bonds";
        } else if (t < 0.54) {
            cursor = lerpPoint(pts[1].x, pts[1].y, pts[2].x, pts[2].y, (t - 0.30) / 0.24);
            caption = "2. Match each atom's number (turns green when full)";
        } else if (t < 0.72) {
            cursor = lerpPoint(pts[2].x, pts[2].y, pts[3].x, pts[3].y, (t - 0.54) / 0.18);
            caption = "3. Bonds cannot cross; connect all atoms into 1 network";
        } else {
            cursor = pts[3];
            caption = "Solved! Every atom matches and all are connected.";
        }

        drawCursor(g, cursor.x, cursor.y, t);
        drawCaption(g, caption, x + w / 2, y + h - 14);
    }

    private void drawPipesDemo(Graphics2D g, int x, int y, int w, int h, double t) {
        int captionH = 42;
        int cs = Math.max(24, Math.min(82, Math.min(w - 40, h - captionH - 20) / 3));
        int ox = x + (w - cs * 3) / 2;
        int oy = y + (h - captionH - cs * 3) / 2;

        // 3x3: S(0,0)=R(2), P(0,1)=L+D(12), P(1,1)=U+D(5), P(2,1)=U+R(3), T(2,2)=L(8)
        int m01 = (t >= 0.25) ? 12 : 6;
        int m11 = (t >= 0.50) ? 5 : 10;
        int m21 = (t >= 0.72) ? 3 : 6;
        boolean f01 = (m01 == 12);
        boolean f11 = f01 && (m11 == 5);
        boolean f21 = f11 && (m21 == 3);
        boolean f22 = f21;

        g.setColor(f22 ? new Color(67, 160, 71) : new Color(37, 44, 58));
        g.fill(new RoundRectangle2D.Double(ox - 8, oy - 8, cs * 3 + 16, cs * 3 + 16, 16, 16));

        char[][] tp = {{'S', 'P', '.'}, {'.', 'P', '.'}, {'.', 'P', 'T'}};
        int[][] mk = {{2, m01, 0}, {0, m11, 0}, {0, m21, 8}};
        boolean[][] fl = {{true, f01, false}, {false, f11, false}, {false, f21, f22}};

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                int cx = ox + c * cs;
                int cy = oy + r * cs;
                g.setColor(new Color(30, 35, 46));
                g.fill(new RoundRectangle2D.Double(cx + 2, cy + 2, cs - 4, cs - 4, 10, 10));
                if (tp[r][c] != '.') {
                    drawMiniPipe(g, tp[r][c], mk[r][c], fl[r][c], cx, cy, cs);
                }
            }
        }

        Point cursor;
        String caption;
        if (t < 0.25) {
            cursor = new Point(ox + cs + cs / 2, oy + cs / 2);
            caption = "1. Click a pipe to rotate it clockwise (right-click reverse)";
        } else if (t < 0.50) {
            cursor = lerpPoint(ox + cs + cs / 2, oy + cs / 2, ox + cs + cs / 2, oy + cs + cs / 2, (t - 0.25) / 0.25);
            caption = "2. Connect pipes to guide water from the blue source";
        } else if (t < 0.72) {
            cursor = lerpPoint(ox + cs + cs / 2, oy + cs + cs / 2, ox + cs + cs / 2, oy + 2 * cs + cs / 2, (t - 0.50) / 0.22);
            caption = "3. Route the flow to every white target flask";
        } else {
            cursor = new Point(ox + cs + cs / 2, oy + 2 * cs + cs / 2);
            caption = "Solved! All target flasks filled with water.";
        }

        drawCursor(g, cursor.x, cursor.y, t);
        drawCaption(g, caption, x + w / 2, y + h - 14);
    }

    private void drawMiniPipe(Graphics2D g, char type, int mask, boolean filled, int x, int y, int cs) {
        double w = cs * 0.3;
        double cx = x + cs / 2.0;
        double cy = y + cs / 2.0;
        Color water = new Color(108, 140, 255);
        Color empty = new Color(74, 79, 95);

        java.awt.geom.Area pipe = new java.awt.geom.Area(new RoundRectangle2D.Double(cx - w / 2, cy - w / 2, w, w, w / 2, w / 2));
        if ((mask & 1) != 0) pipe.add(new java.awt.geom.Area(new Rectangle2D.Double(cx - w / 2, y, w, cs / 2.0)));
        if ((mask & 4) != 0) pipe.add(new java.awt.geom.Area(new Rectangle2D.Double(cx - w / 2, cy, w, cs / 2.0)));
        if ((mask & 8) != 0) pipe.add(new java.awt.geom.Area(new Rectangle2D.Double(x, cy - w / 2, cs / 2.0, w)));
        if ((mask & 2) != 0) pipe.add(new java.awt.geom.Area(new Rectangle2D.Double(cx, cy - w / 2, cs / 2.0, w)));

        g.setColor(filled ? water : empty);
        g.fill(pipe);
        g.setStroke(new BasicStroke(2f));
        g.setColor(Color.BLACK);
        g.draw(pipe);

        if (type == 'S' || type == 'T') {
            double r = cs * 0.34;
            Ellipse2D flask = new Ellipse2D.Double(cx - r, cy - r, r * 2, r * 2);
            g.setColor((type == 'S' || filled) ? water : new Color(241, 243, 248));
            g.fill(flask);
            g.setColor(Color.BLACK);
            g.draw(flask);
        }
    }

    private void drawMiniSign(Graphics2D g, char sign, int cx, int cy, int cs, boolean err) {
        int r = Math.max(8, cs / 6);
        g.setColor(new Color(23, 26, 33));
        g.fill(new Ellipse2D.Double(cx - r, cy - r, r * 2, r * 2));
        g.setColor(err ? new Color(211, 107, 107) : new Color(241, 243, 248));
        g.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        double d = r * 0.5;
        if (sign == '=') {
            g.draw(new Line2D.Double(cx - d, cy - d / 2, cx + d, cy - d / 2));
            g.draw(new Line2D.Double(cx - d, cy + d / 2, cx + d, cy + d / 2));
        } else {
            g.draw(new Line2D.Double(cx - d, cy - d, cx + d, cy + d));
            g.draw(new Line2D.Double(cx - d, cy + d, cx + d, cy - d));
        }
    }

    private void drawCursor(Graphics2D g, int cx, int cy, double t) {
        double pulse = Math.abs(Math.sin(t * Math.PI * 6));
        g.setColor(new Color(255, 214, 102, (int) (80 + 100 * pulse)));
        g.setStroke(new BasicStroke(2.5f));
        double r = 10 + 6 * pulse;
        g.draw(new Ellipse2D.Double(cx - r, cy - r, r * 2, r * 2));

        Path2D arrow = new Path2D.Double();
        arrow.moveTo(cx, cy);
        arrow.lineTo(cx, cy + 16);
        arrow.lineTo(cx + 5, cy + 12);
        arrow.lineTo(cx + 10, cy + 18);
        arrow.lineTo(cx + 12, cy + 17);
        arrow.lineTo(cx + 7, cy + 11);
        arrow.lineTo(cx + 13, cy + 11);
        arrow.closePath();

        g.setColor(new Color(241, 243, 248));
        g.fill(arrow);
        g.setStroke(new BasicStroke(1.5f));
        g.setColor(Color.BLACK);
        g.draw(arrow);
    }

    private void drawCaption(Graphics2D g, String text, int centerX, int baselineY) {
        g.setFont(new Font("Comic Sans MS", Font.BOLD, 15));
        g.setColor(new Color(241, 243, 248));
        FontMetrics fm = g.getFontMetrics();
        g.drawString(text, centerX - fm.stringWidth(text) / 2, baselineY);
    }

    private Point lerpPoint(int x1, int y1, int x2, int y2, double ratio) {
        double k = Math.max(0.0, Math.min(1.0, ratio));
        return new Point((int) (x1 + (x2 - x1) * k), (int) (y1 + (y2 - y1) * k));
    }
}
