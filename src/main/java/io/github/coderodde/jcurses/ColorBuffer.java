package io.github.coderodde.jcurses;

import static io.github.coderodde.jcurses.MiscUtils.checkIsPositive;
import static io.github.coderodde.jcurses.MiscUtils.checkIsWithinRange;
import static io.github.coderodde.jcurses.MiscUtils.isOutsideOfRange;
import javafx.scene.paint.Color;

/**
 *
 */
public class ColorBuffer {
  
    private final Color[][] backgroundColorBuffer;
    private final Color[][] foregroundColorBuffer;
    private final int       width;
    private final int       height;
    
    public ColorBuffer(int width, int height) {
        
        backgroundColorBuffer = new Color[this.height = checkIsPositive(height)]
                                         [this.width  = checkIsPositive(width)];
        
        foregroundColorBuffer = new Color[height]
                                         [width];
    }
    
    public Color getBackgroundColor(int row, int column) {
        return backgroundColorBuffer[checkIsWithinRange(row,    height)]
                                    [checkIsWithinRange(column, width)];
    }
    
    public Color getForegroundColor(int row, int column) {
        return foregroundColorBuffer[checkIsWithinRange(row,    height)]
                                    [checkIsWithinRange(column, width)];
    }
    
    public void setBackgroundColor(int row, int column, Color color) {
        if (isOutsideOfRange(row,    height) ||
            isOutsideOfRange(column, width)) {
            return;
        }
        
        backgroundColorBuffer[row][column] = color;
    }
    
    public void setForegroundColor(int row, int column, Color color) {
        if (isOutsideOfRange(row,    height) ||
            isOutsideOfRange(column, width)) {
            return;
        }
        
        foregroundColorBuffer[row][column] = color;
    }
}
