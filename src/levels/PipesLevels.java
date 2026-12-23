package levels;

public class PipesLevels {

    // S = source, T = target flask, P = pipe, .. = empty | hex = openings (1 up, 2 right, 4 down, 8 left)
    public static final int[] PAR_TIMES = {20, 30, 40, 60, 80, 100, 130, 160, 200, 240};

    public static final String[][] LEVELS = {
            { // LEVEL 1
                    ".. .. .. ..",
                    ".. T4 P6 S8",
                    ".. P5 P5 ..",
                    ".. P3 P9 .."
            },
            { // LEVEL 2
                    "P9 .. P8 ..",
                    "PC .. P8 P6",
                    "P6 PA PA PC",
                    "T1 .. .. S1"
            },
            { // LEVEL 3
                    ".. .. .. .. P5",
                    ".. .. P8 .. ..",
                    ".. .. P2 .. PC",
                    "P6 PA PC .. PA",
                    "T1 .. P3 PA S8"
            },
            { // LEVEL 4
                    ".. .. .. P6 S8",
                    "T2 PA PC P5 ..",
                    "T2 PA PB P9 ..",
                    "PE P5 P5 .. P4",
                    "PC P6 .. .. P9"
            },
            { // LEVEL 5
                    "P6 PC P6 S8 .. P3",
                    "P5 P3 P9 PA .. PA",
                    "P5 P6 PA PC .. P5",
                    "P5 .. PA PB .. ..",
                    "P3 PE PA PC .. ..",
                    ".. T1 T2 P9 .. PA"
            },
            { // LEVEL 6
                    ".. PA .. PC P6 T4",
                    "PC P3 PD S4 P6 P9",
                    "P6 .. PD P5 P5 PC",
                    "P5 .. .. P7 P9 ..",
                    "P3 P3 .. P3 PA PC",
                    "P7 P6 PC P9 T2 P9"
            },
            { // LEVEL 7
                    "P5 P6 PA PA PA PC P5",
                    "T2 P9 PB .. P2 P5 P8",
                    "PC PE .. P2 .. P5 PA",
                    "P7 P1 P8 P1 P9 P5 PA",
                    "P6 PA PA PA PC P5 P9",
                    "P3 T8 P7 PC P5 P5 PA",
                    "P5 P5 P4 P5 P3 PB S8"
            },
            { // LEVEL 8
                    "P5 P3 P2 P6 P3 P5 P5",
                    "PC P2 PC P3 S4 P5 P1",
                    "P9 P2 P4 P3 P3 PC P5",
                    "P6 P5 P5 P1 P7 P3 PC",
                    "PD PB P3 P6 PA PE PD",
                    "T2 PA PA P9 P1 P5 P5",
                    "PD P6 P2 P4 P9 T1 T1"
            },
            { // LEVEL 9
                    "P1 PD P8 P5 PA P5 T4 P5",
                    "P2 PE P3 P6 PC P6 P9 P1",
                    "PA P5 PC P3 P6 P9 P3 P5",
                    "P5 P9 P3 P3 P5 PC PA PA",
                    "PD PA P6 PC P3 PC PA P3",
                    "P5 P9 P5 P7 PA PB PC PB",
                    "S2 PC P5 P5 P6 PA P9 P6",
                    "P5 P3 P9 T1 T1 P6 P8 P9"
            },
            { // LEVEL 10
                    "PA P5 P3 T4 P5 P1 P7 P5",
                    "P6 PA PA PD PA PE P4 PC",
                    "P5 P5 P6 PD P5 P5 PA P6",
                    "P5 P6 T1 P5 P2 P6 PA PC",
                    "P5 P9 P5 P3 PE P9 P6 P5",
                    "P5 PA P9 P8 P5 P6 T2 P9",
                    "P5 PC S4 P6 P9 PC PB P2",
                    "T1 PD P3 P9 PA P7 P8 P4"
            }
    };

    private PipesLevels() {
    }
}
