package io.github.coderodde.textui;

import static io.github.coderodde.textui.MiscUtils.checkIsPositive;

/**
 *
 * @author rodio
 */
public class Window {

    private int startX;
    private int startY;
    private int height;
    private int width;
    
    private CharBuffer  charBuffer;
    private ColorBuffer colorBuffer;
    
    public Window(int width, int height) {
        this.width      = checkIsPositive(width);
        this.height     = checkIsPositive(height);
        
        charBuffer  = new CharBuffer (width, height);
        colorBuffer = new ColorBuffer(width, height); 
    }
    
    public void moveTo(int x, int y) {
        startX = x;
        startY = y;
    }
}
