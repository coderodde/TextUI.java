package io.github.coderodde.textui;

import static io.github.coderodde.textui.WindowBorderLine.Thickness.DOUBLE;
import java.util.Objects;
import javafx.scene.paint.Color;

import static io.github.coderodde.textui.WindowBorderLine.Thickness.SINGLE;

/**
 *
 */
public final class  WindowBorderCorner {
    
    private final Window    ownerWindow;
    private final Color     backgroundColor;
    private final Color     foregroundColor;
    
    public WindowBorderCorner(Window  ownerWindow,
                              Color   backgroundColor,
                              Color   foregroundColor) {
        
        this.ownerWindow     = Objects.requireNonNull(ownerWindow);
        this.backgroundColor = Objects.requireNonNull(backgroundColor);
        this.foregroundColor = Objects.requireNonNull(foregroundColor);
        
        buildCharMap();
    }
    
    public enum Location {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT;
    }
    
    private static final char[][] CORNER_CHARACTERS = {
        {'┌', '╓', '╒', '╔'},
        {'┐', '╖', '╕', '╗'},
        {'└', '╙', '╘', '╚'},
        {'┘', '╜', '╛', '╝'}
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
        
        if (horizontal.thickness() == DOUBLE) {
            index |= 1;
        }
        
        return CORNER_CHARACTERS[location.ordinal()][index];
    }
    
    public Character getCornerCharacter(BorderLinePair pair) {
        return getCornerCharacter(pair.line1(),
                                  pair.line2(),
                                  pair.intersectionLocation());
        Objects.requireNonNull(pair);
        
        WindowBorderLine line1 = pair.line1();
        WindowBorderLine line2 = pair.line2();
        
        if (line1 == null && line2 == null) {
            return null;
        }
        
        if (line1 != null && line2 != null) {
            return cornerCharMap.getOrDefault(pair, null);
        }
        
        if (line1 != null) {
            switch (line1.position()) {
                case TOP:
                case BOTTOM:
                    return line1.thickness() == SINGLE 
                            ? Window.CHAR_SINGLE_HORIZONTAL
                            : Window.CHAR_DOUBLE_HORIZONTAL;
                    
                case LEFT:
                case RIGHT:
                    return line1.thickness() == SINGLE
                            ? Window.CHAR_SINGLE_VERTICAL
                            : Window.CHAR_DOUBLE_VERTICAL;
            }
        }
        
        switch (line2.position()) {
            case TOP:
            case BOTTOM:
                return line2.thickness() == SINGLE 
                        ? Window.CHAR_SINGLE_HORIZONTAL
                        : Window.CHAR_DOUBLE_HORIZONTAL;

            case LEFT:
            case RIGHT:
                return line2.thickness() == SINGLE
                        ? Window.CHAR_SINGLE_VERTICAL
                        : Window.CHAR_DOUBLE_VERTICAL;
                
            default:
                throw new IllegalStateException("Should not get here.");
        }
    }
    
    private void buildCharMap() {
        for (WindowBorderLine line1 : ownerWindow.getWindowBorderLineList()) {
            for (WindowBorderLine line2 :
                    ownerWindow.getWindowBorderLineList()) {
                
                for (WindowBorderCorner corner 
                        : ownerWindow.getWindowBorderCornerList()) {


                }
            }
        }
    }
}
