package io.github.coderodde.jcurses;

import static io.github.coderodde.jcurses.MiscUtils.checkIsPositive;
import static io.github.coderodde.jcurses.MiscUtils.isOutsideOfRange;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javafx.geometry.Bounds;
import javafx.scene.Cursor;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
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
    
    private Window draggedWindow;
    private int dragOffsetX;
    private int dragOffsetY;
    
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
        
        installMouseListeners();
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
        clearBuffers();
        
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
        
        
        gc.fillRect(x, 
                    y,
                    characterWidth, 
                    characterHeight);
        
        if (ch != null && ch != ' ') {
            gc.setFill(fg != null ? fg : foregroundColor);
            
            gc.fillText(String.valueOf(ch), 
                        x,
                        y + characterBaseline);
        }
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
    
    public boolean containsCell(int x, int y) {
        return 0 <= x && x < width &&
               0 <= y && y < height;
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
    
    private void installMouseListeners() {
        setOnMousePressed (this::handleMousePressed);
        setOnMouseDragged (this::handleMouseDragged);
        setOnMouseReleased(this::handleMouseReleased);
        
        setOnMouseMoved(e -> {
            int x = (int) Math.floor(e.getX() / characterWidth);
            int y = (int) Math.floor(e.getY() / characterHeight);
            
            Window wnd = peekWindow(x, y);
            
            setCursor(wnd != null && wnd.containsTopBorderCell(x, y)
                      ? Cursor.MOVE
                      : Cursor.DEFAULT);
        });
    }
    
    private void handleMousePressed(MouseEvent e) {
        if (e.getButton() != MouseButton.PRIMARY) {
            return;
        }
        
        int x = (int) Math.floor(e.getX() / characterWidth);
        int y = (int) Math.floor(e.getY() / characterHeight);
        
        Window wnd = peekWindow(x, y);
        
        if (wnd == null) {
            return;
        }
        
        moveWindowToFront(wnd);
        
        if (wnd.containsTopBorderCell(x, y)) {
            draggedWindow = wnd;
            
            dragOffsetX = x - wnd.getStartX();
            dragOffsetY = y - wnd.getStartY();
        }
        
        draw();
    }
    
    private void handleMouseDragged(MouseEvent e) {
        if (draggedWindow == null) {
            return;
        }
        
        int x = (int) Math.floor(e.getX() / characterWidth);
        int y = (int) Math.floor(e.getY() / characterHeight);
        
        int newX = x - dragOffsetX;
        int newY = y - dragOffsetY;
        
        newX = Math.clamp(newX, 1 - draggedWindow.getWidth(), width - 1);
        newY = Math.clamp(newY, 0, height - 1);
        
        draggedWindow.moveTo(newX, newY);
        
        draw();
    }
    
    private void handleMouseReleased(MouseEvent e) {
        if (e.getButton() == MouseButton.PRIMARY) {
            draggedWindow = null;
        }
    }
    
    private void clearBuffers() {
        for (int row = 0; row < height; ++row) {
            for (int column = 0; column < width; ++column) {
                characterBuffer.set(row, column, ' ');
                
                colorBuffer.setBackgroundColor(row, 
                                               column, 
                                               backgroundColor);
                
                colorBuffer.setForegroundColor(row,
                                               column, 
                                               foregroundColor);
            }
        }
    }
}
