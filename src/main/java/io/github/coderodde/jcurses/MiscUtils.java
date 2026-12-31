package io.github.coderodde.jcurses;

import javafx.stage.Screen;

/**
 *
 */
public final class MiscUtils {
    
    private MiscUtils() {}
    
    public static int getMonitorWidth() {
        return (int) Screen.getPrimary().getBounds().getWidth();
    }
    
    public static int getMonitorHeight() {
        return (int) Screen.getPrimary().getBounds().getHeight();
    }
    
    public static int checkIsPositive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException(
                "The input value is not positive: " + value);
        }
        
        return value;
    }
    
    public static boolean isOutsideOfRange(int index, int length) {
        return index < 0 || index >= length;
    }
    
    public static int checkIsWithinRange(int index, int len) {
        if (index < 0) {
            throw new IndexOutOfBoundsException(
                "The index %d is negative.".formatted(index));
        }
        
        if (index >= len) {
            throw new IndexOutOfBoundsException(
                "The index %d is too large for length %d.".formatted(index, len)
            );
        }
        
        return index;
    }
}
