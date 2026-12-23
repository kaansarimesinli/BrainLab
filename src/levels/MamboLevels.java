package levels;

public class MamboLevels {

    // C = circle, S = square, . = empty cell, '=' same, 'x' different (between cells)
    public static final int[] PAR_TIMES = {30, 45, 60, 90, 110, 130, 160, 240, 300, 360};

    public static final String[][] LEVELS = {
            { // LEVEL 1
                    ". S C S",
                    "       ",
                    "S . S .",
                    "       ",
                    "S S . C",
                    "       ",
                    "C . . ."
            },
            { // LEVEL 2
                    "C . C .",
                    "       ",
                    ". Sx. .",
                    "       ",
                    ". C . C",
                    "       ",
                    "C=. . ."
            },
            { // LEVEL 3
                    ". . . .",
                    "       ",
                    "C .xC .",
                    "       ",
                    ". .xC C",
                    "x      ",
                    ". . . ."
            },
            { // LEVEL 4
                    ". C S . . S",
                    "           ",
                    ". S . C . .",
                    "           ",
                    "S . C C . C",
                    "=          ",
                    ". Cx. S . .",
                    "           ",
                    ". . S . S .",
                    "           ",
                    "S . C S . ."
            },
            { // LEVEL 5
                    ". . . . . C",
                    "           ",
                    "S . . . S .",
                    "           ",
                    ". S=. . C .",
                    "           ",
                    "C . Sx. .x.",
                    "           ",
                    "S . C . C .",
                    "    x      ",
                    ". S . . C ."
            },
            { // LEVEL 6
                    ". . . . . C",
                    "        =  ",
                    ". C .x. . .",
                    "      x    ",
                    ". S . .x. S",
                    "      =    ",
                    ". . S . S C",
                    "           ",
                    "S . . . . .",
                    "           ",
                    ". . Sx. . ."
            },
            { // LEVEL 7
                    ". . . . . .",
                    "  x     x  ",
                    ". .=C . S .",
                    "=     x    ",
                    ". . . . . .",
                    "           ",
                    ". . . . . .",
                    "        = =",
                    ". C S . . .",
                    "           ",
                    ". . .xC C ."
            },
            { // LEVEL 8
                    ". S . . C . . .",
                    "x              ",
                    "S=. . S C . C C",
                    "               ",
                    ". . . .x. . C .",
                    "               ",
                    "C . . . S . S .",
                    "               ",
                    "S C . S . C S S",
                    "               ",
                    ". S . C . S . .",
                    "        x      ",
                    "C . . . . . C .",
                    "               ",
                    ". C . . . C . ."
            },
            { // LEVEL 9
                    ". C S . . . . .",
                    "        =      ",
                    "C . . . . . . C",
                    "x              ",
                    ". .xC . . C . .",
                    "               ",
                    ". . C . . . C .",
                    "  x            ",
                    ". C . C C . . .",
                    "               ",
                    "S C . C . . . .",
                    "               ",
                    ". . . . C .x. S",
                    "        x   =  ",
                    ". . . . . S . C"
            },
            { // LEVEL 10
                    ". . . . S . . .",
                    "               ",
                    ". C S . .=. . .",
                    "               ",
                    ". .x. . . . .x.",
                    "x       =   =  ",
                    "S . . . . . . S",
                    "               ",
                    ". . . . . C . .",
                    "    =          ",
                    ". C . . . . . C",
                    "               ",
                    ".xC . . . . S .",
                    "      x        ",
                    "C .x. . . C . ."
            }
    };

    public static final String[][] SOLUTIONS = {
            { // LEVEL 1
                    "CSCS",
                    "SCSC",
                    "SSCC",
                    "CCSS"
            },
            { // LEVEL 2
                    "CSCS",
                    "SSCC",
                    "SCSC",
                    "CCSS"
            },
            { // LEVEL 3
                    "SCSC",
                    "CSCS",
                    "SSCC",
                    "CCSS"
            },
            { // LEVEL 4
                    "CCSSCS",
                    "CSCCSS",
                    "SSCCSC",
                    "SCSSCC",
                    "CCSCSS",
                    "SSCSCC"
            },
            { // LEVEL 5
                    "SCCSSC",
                    "SCCSSC",
                    "CSSCCS",
                    "CSSCSC",
                    "SCCSCS",
                    "CSSCCS"
            },
            { // LEVEL 6
                    "SCSSCC",
                    "SCCSCS",
                    "CSCCSS",
                    "CSSCSC",
                    "SCCSCS",
                    "CSSCSC"
            },
            { // LEVEL 7
                    "CSCSCS",
                    "SCCSSC",
                    "SCSCCS",
                    "CSCSSC",
                    "SCSCSC",
                    "CSSCCS"
            },
            { // LEVEL 8
                    "CSCSCCSS",
                    "SSCSCSCC",
                    "CCSCSSCS",
                    "CSSCSCSC",
                    "SCCSCCSS",
                    "SSCCSSCC",
                    "CCSSCSCS",
                    "SCSCSCSC"
            },
            { // LEVEL 9
                    "CCSSCCSS",
                    "CCSSCSSC",
                    "SSCCSCCS",
                    "CSCSSCCS",
                    "SCSCCSSC",
                    "SCSCSCSC",
                    "CSCSCSCS",
                    "SSCCSSCC"
            },
            { // LEVEL 10
                    "CSSCSCCS",
                    "SCSCSSCC",
                    "CSCSCSSC",
                    "SCCSCCSS",
                    "CSSCSCCS",
                    "SCSSCSCC",
                    "SCCSCSSC",
                    "CSCCSCSS"
            }
    };

    private MamboLevels() {
    }
}
