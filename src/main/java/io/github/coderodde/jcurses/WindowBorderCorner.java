package io.github.coderodde.jcurses;

import static io.github.coderodde.jcurses.WindowBorderLine.Thickness.DOUBLE;
import java.util.Objects;
import javafx.scene.paint.Color;

/**
 *
 */
public final class  WindowBorderCorner {
    
    private final Color     backgroundColor;
    private final Color     foregroundColor;
    
    public WindowBorderCorner(Color   backgroundColor,
                              Color   foregroundColor) {
        
        this.backgroundColor = Objects.requireNonNull(backgroundColor);
        this.foregroundColor = Objects.requireNonNull(foregroundColor);
    }
    
    public enum Location {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT;
    }
    
    private static final char[][] CORNER_CHARACTERS = {
        {'\u250C', '\u2553', '\u2552', '\u2554'}, // ┌ ╓ ╒ ╔
        {'\u2510', '\u2556', '\u2555', '\u2557'}, // ┐ ╖ ╕ ╗
        {'\u2514', '\u2559', '\u2558', '\u255A'}, // └ ╙ ╘ ╚
        {'\u2518', '\u255C', '\u255B', '\u255D'}  // ┘ ╜ ╛ ╝
    };
    
    public Color backgroundColor() {
        return backgroundColor;
    }
    
    public Color foregroundColor() {
        return foregroundColor;
    }
    
    public static Character getCornerCharacter(WindowBorderLine horizontal,
                                               WindowBorderLine vertical,
                                               Location location) {
        
        if (horizontal == null && vertical == null) {
            return null;
        }
        
        if (horizontal == null) {
            return vertical.thickness() == DOUBLE
                ? Window.CHAR_DOUBLE_VERTICAL
                : Window.CHAR_SINGLE_VERTICAL;
        }
        
        if (vertical == null) {
            return horizontal.thickness() == DOUBLE
                ? Window.CHAR_DOUBLE_HORIZONTAL
                : Window.CHAR_SINGLE_HORIZONTAL;
        }
        
        int index = 0;
        
        if (horizontal.thickness() == DOUBLE) {
            index |= 2;
        }
        
        if (vertical.thickness() == DOUBLE) {
            index |= 1;
        }
        
        return CORNER_CHARACTERS[location.ordinal()][index];
    }
    
    public Character getCornerCharacter(BorderLinePair pair) {
        return getCornerCharacter(pair.line1(),
                                  pair.line2(),
                                  pair.intersectionLocation());
    }
}
