package io.github.coderodde.textui;

import static io.github.coderodde.textui.WindowBorderLine.Thickness.DOUBLE;
import static io.github.coderodde.textui.WindowBorderLine.Thickness.SINGLE;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javafx.scene.paint.Color;

/**
 *
 */
public final class  WindowBorderCorner {
    
    private final Window    ownerWindow;
    private final Color     backgroundColor;
    private final Color     foregroundColor;
    
    private final Map<BorderLinePair, 
                      Character> cornerCharMap = new HashMap<>();
    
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
    
    public Color backgroundColor() {
        return backgroundColor;
    }
    
    public Color foregroundColor() {
        return foregroundColor;
    }
    
    public Character getCornerCharacter(BorderLinePair pair) {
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
        for (WindowBorderLine line : ownerWindow.getWindowBorderLineList()) {
            for (WindowBorderCorner corner 
                    : ownerWindow.getWindowBorderCornerList()) {
                
                
            }
        }
    }
}
