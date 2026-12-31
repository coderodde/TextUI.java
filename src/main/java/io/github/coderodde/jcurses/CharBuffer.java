package io.github.coderodde.jcurses;

import static io.github.coderodde.jcurses.MiscUtils.checkIsPositive;
import static io.github.coderodde.jcurses.MiscUtils.checkIsWithinRange;
import static io.github.coderodde.jcurses.MiscUtils.isOutsideOfRange;

/**
 *
 */
public final class CharBuffer {

    private final Character[][] buffer;
    private final int           width;
    private final int           height;
    
    public CharBuffer(int width, int height) {
        buffer = new Character[this.height = checkIsPositive(height)][
                               this.width  = checkIsPositive(width)];
    }
    
    public Character get(int row, int column) {
        return buffer[checkIsWithinRange(row,    height)]
                     [checkIsWithinRange(column, width)];
    }
    
    public void set(int row, int column, Character ch) {
        if (isOutsideOfRange(row,    height) ||
            isOutsideOfRange(column, width)) {
            return;
        }
        
        buffer[row][column] = ch;
    }
}
