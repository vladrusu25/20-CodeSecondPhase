package com.example.cleanversion;

import javafx.scene.paint.Color;
import java.util.ArrayList;

public class PossibleColors {

        public ArrayList<Color> colors = new ArrayList<>();
        public PossibleColors () {
            // Add 50 distinct and visually distinguishable colors
            colors.add(Color.RED);
            colors.add(Color.BLUE);
            colors.add(Color.GREEN);
            colors.add(Color.YELLOW);
            colors.add(Color.ORANGE);
            colors.add(Color.PURPLE);
            colors.add(Color.PINK);
            colors.add(Color.BROWN);
            colors.add(Color.CYAN);
            colors.add(Color.MAGENTA);

            colors.add(Color.DARKRED);
            colors.add(Color.DARKBLUE);
            colors.add(Color.DARKGREEN);
            colors.add(Color.DARKORANGE);
            colors.add(Color.DARKGOLDENROD);
            colors.add(Color.DARKKHAKI);
            colors.add(Color.DARKSALMON);
            colors.add(Color.DARKSEAGREEN);
            colors.add(Color.DARKSLATEBLUE);
            colors.add(Color.DARKTURQUOISE);

            colors.add(Color.DEEPPINK);
            colors.add(Color.DEEPSKYBLUE);
            colors.add(Color.FORESTGREEN);
            colors.add(Color.GOLD);
            colors.add(Color.CRIMSON);
            colors.add(Color.INDIGO);
            colors.add(Color.LIME);
            colors.add(Color.MAROON);
            colors.add(Color.MEDIUMBLUE);
            colors.add(Color.MEDIUMORCHID);

            colors.add(Color.MEDIUMSEAGREEN);
            colors.add(Color.MEDIUMSPRINGGREEN);
            colors.add(Color.MEDIUMTURQUOISE);
            colors.add(Color.MEDIUMVIOLETRED);
            colors.add(Color.NAVY);
            colors.add(Color.OLIVE);
            colors.add(Color.ORANGERED);
            colors.add(Color.PALEVIOLETRED);
            colors.add(Color.ROYALBLUE);
            colors.add(Color.SEAGREEN);

            colors.add(Color.SIENNA);
            colors.add(Color.SKYBLUE);
            colors.add(Color.SLATEBLUE);
            colors.add(Color.SPRINGGREEN);
            colors.add(Color.STEELBLUE);
            colors.add(Color.TAN);
            colors.add(Color.TEAL);
            colors.add(Color.THISTLE);
            colors.add(Color.TOMATO);
            colors.add(Color.TURQUOISE);

        }
        public Color getColor(int i) {
            return colors.get(i);
        }
    }

