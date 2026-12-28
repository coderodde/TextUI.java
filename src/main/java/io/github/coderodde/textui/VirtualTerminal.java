package io.github.coderodde.textui;

import static io.github.coderodde.textui.MiscUtils.checkIsPositive;
import static io.github.coderodde.textui.MiscUtils.isOutsideOfRange;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javafx.geometry.Bounds;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

/**
 *
 */
public final class VirtualTerminal extends Canvas {
    
    private static final int DEFAULT_FONT_SIZE          = 12;
    private static final Color DEFAULT_BACKGROUND_COLOR = Color.BLACK;
    private static final Color DEFAULT_FOREGROUND_COLOR = Color.WHITE;
    
    private final int width;
    private final int height;
    
    private Font font    = Font.font("Monospaced", DEFAULT_FONT_SIZE);
    
    private final int characterWidth;
    private final int characterHeight;
    private final int characterBaseline;
    
    private Color backgroundColor = DEFAULT_BACKGROUND_COLOR;
    private Color foregroundColor = DEFAULT_FOREGROUND_COLOR;
    
    private CharBuffer  characterBuffer;
    private ColorBuffer colorBuffer;
    
    private final List<Window> windowStack = new ArrayList<>();
    
    public VirtualTerminal(int width,
                           int height,
                           int fontSize) {
        
        this.width      = checkIsPositive(width);
        this.height     = checkIsPositive(height);
        this.font       = Font.font("Monospaced", fontSize);
        
        Text text = new Text("M");
        text.setFont(font);
        
        Bounds b = text.getLayoutBounds();
        
        this.characterWidth     = (int) Math.ceil(b.getWidth());
        this.characterHeight    = (int) Math.ceil(b.getHeight());
        this.characterBaseline  = (int) text.getBaselineOffset();
        
        setWidth (width  * characterWidth);
        setHeight(height * characterHeight);
        
        getGraphicsContext2D().setFont(font);
        
        characterBuffer = new CharBuffer (width, height);
        colorBuffer     = new ColorBuffer(width, height);
    }
    
    public VirtualTerminal(int width, int height) {
        this(width, height, DEFAULT_FONT_SIZE);
    }
    
    public CharBuffer getCharacterBuffer() {
        return characterBuffer;
    }
    
    public ColorBuffer getColorBuffer() {
        return colorBuffer;
    }
    
    public Color getBackgroundColor() {
        return backgroundColor;
    }
    
    public Color getForegroundColor() {
        return foregroundColor;
    }
    
    public void setBackgroundColor(Color c) {
        if (c != null) {
            backgroundColor = c;
        }
    }
    
    public void setForegroundColor(Color c) {
        if (c != null) {
            foregroundColor = c;
        }
    }
    
    public void setCharacterBuffer(CharBuffer buf) {
        characterBuffer = buf;
    }
    
    public void setColorBuffer(ColorBuffer buf) {
        colorBuffer = buf;
    }
    
    public void clear() {
        var gc = getGraphicsContext2D();
        
        gc.setFill(backgroundColor);
        
        gc.fillRect(0,
                    0,
                    getWidth(), 
                    getHeight());
    }
    
    public void draw() {
        for (Window wnd : windowStack) {
            wnd.draw();
        }
        
        drawImpl();
    }
    
    public void drawCharacter(int row, 
                              int column,
                              Character ch) {
        
        if (isOutsideOfRange(row,    height) ||
            isOutsideOfRange(column, width)) {
            return;
        }
        
        var gc = getGraphicsContext2D();
        
        int x = column * characterWidth;
        int y = row    * characterHeight;
        
        Color bg = colorBuffer.getBackgroundColor(row, column);
        Color fg = colorBuffer.getForegroundColor(row, column);
        
        gc.setFill(bg != null ? bg : backgroundColor);
        
        if (ch != null && ch != ' ') {
            gc.setFill(fg != null ? fg : foregroundColor);
            gc.fillText(String.valueOf(ch), x, y + characterBaseline);
        }
        
//        gc.fillRect(x, 
//                    y, 
//                    characterWidth, 
//                    characterHeight);
//        
//        gc.setFill(foregroundColor != null
//                ?  foregroundColor
//                : colorBuffer.getForegroundColor(row, column));
//        
//        if (ch == null) {
//            gc.fillText(" ", x, y + characterBaseline);
//        } else {
//            gc.fillText(String.valueOf(ch), x, y + characterBaseline);
//        }
    }
    
    public void moveWindowToFront(Window wnd) {
        windowStack.remove(wnd);  // Remove the wnd from its current location.
        windowStack.addLast(wnd); // Put the wnd on top of all other windows.
    }
    
    public Window peekWindow(int cursorX, int cursorY) {
        for (int i = windowStack.size() - 1; i >= 0; --i) {
            Window wnd = windowStack.get(i);
            
            if (wnd.containsCell(cursorX, cursorY)) {
                return wnd;
            }
        }
        
        return null;
    }
    
    public void pushWindow(Window wnd) {
        windowStack.addLast(Objects.requireNonNull(wnd));
    }
    
    public GraphicsContext getGraphicsContext() {
        return super.getGraphicsContext2D();
    }

    private void drawImpl() {
        for (int row = 0; row < height; ++row) {
            for (int column = 0; column < width; ++column) {
                
                drawCharacter(row, 
                              column,
                              characterBuffer.get(row, column));
            }
        }
    }
}
