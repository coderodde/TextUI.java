package io.github.coderodde.textui;

import static io.github.coderodde.textui.MiscUtils.checkIsPositive;
import static io.github.coderodde.textui.MiscUtils.isOutsideOfRange;
import static io.github.coderodde.textui.WindowBorderCorner.Location.BOTTOM_LEFT;
import static io.github.coderodde.textui.WindowBorderCorner.Location.BOTTOM_RIGHT;
import static io.github.coderodde.textui.WindowBorderCorner.Location.TOP_LEFT;
import static io.github.coderodde.textui.WindowBorderCorner.Location.TOP_RIGHT;
import static io.github.coderodde.textui.WindowBorderLine.Position.LEFT;
import static io.github.coderodde.textui.WindowBorderLine.Position.TOP;
import static io.github.coderodde.textui.WindowBorderLine.Thickness.DOUBLE;
import static io.github.coderodde.textui.WindowBorderLine.Thickness.SINGLE;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javafx.scene.paint.Color;

/**
 *
 * @author rodio
 */
public class Window {

    public static final char CHAR_SINGLE_HORIZONTAL = '\u2500';
    public static final char CHAR_DOUBLE_HORIZONTAL = '\u2550';
    public static final char CHAR_SINGLE_VERTICAL   = '\u2502';
    public static final char CHAR_DOUBLE_VERTICAL   = '\u2551';

    // Top-left corners:
    public static final char CHAR_TOP_LEFT_CORNER_SINGLE_SINGLE = '\u250C'; // ┌
    public static final char CHAR_TOP_LEFT_CORNER_SINGLE_DOUBLE = '\u2553'; // ╓
    public static final char CHAR_TOP_LEFT_CORNER_DOUBLE_SINGLE = '\u2552'; // ╒
    public static final char CHAR_TOP_LEFT_CORNER_DOUBLE_DOUBLE = '\u2554'; // ╔

    // Top-right corners:
    public static final char CHAR_TOP_RIGHT_CORNER_SINGLE_SINGLE = '\u2510'; // ┐
    public static final char CHAR_TOP_RIGHT_CORNER_SINGLE_DOUBLE = '\u2556'; // ╖
    public static final char CHAR_TOP_RIGHT_CORNER_DOUBLE_SINGLE = '\u2555'; // ╕
    public static final char CHAR_TOP_RIGHT_CORNER_DOUBLE_DOUBLE = '\u2557'; // ╗

    // Bottom-left corners:
    public static final char CHAR_BOTTOM_LEFT_CORNER_SINGLE_SINGLE = '\u2514'; // └
    public static final char CHAR_BOTTOM_LEFT_CORNER_SINGLE_DOUBLE = '\u2559'; // ╙
    public static final char CHAR_BOTTOM_LEFT_CORNER_DOUBLE_SINGLE = '\u2558'; // ╘
    public static final char CHAR_BOTTOM_LEFT_CORNER_DOUBLE_DOUBLE = '\u255A'; // ╚

    // Bottom-right corners:
    public static final char CHAR_BOTTOM_RIGHT_CORNER_SINGLE_SINGLE = '\u2518'; // ┘
    public static final char CHAR_BOTTOM_RIGHT_CORNER_SINGLE_DOUBLE = '\u255C'; // ╜
    public static final char CHAR_BOTTOM_RIGHT_CORNER_DOUBLE_SINGLE = '\u255B'; // ╛
    public static final char CHAR_BOTTOM_RIGHT_CORNER_DOUBLE_DOUBLE = '\u255D'; // ╝

    private int startX;
    private int startY;
    private int height;
    private int width;

    private CharBuffer  charBuffer;
    private ColorBuffer colorBuffer;

    private WindowBorderLine windowBorderTop;
    private WindowBorderLine windowBorderRight;
    private WindowBorderLine windowBorderBottom;
    private WindowBorderLine windowBorderLeft;
    
    private WindowBorderCorner windowBorderCornerTopLeft;
    private WindowBorderCorner windowBorderCornerTopRight;
    private WindowBorderCorner windowBorderCornerBottomLeft;
    private WindowBorderCorner windowBorderCornerBottomRight;

    private final VirtualTerminal terminal;

    public Window(VirtualTerminal terminal,
                  int             width, 
                  int             height) {

        this.terminal   = Objects.requireNonNull(terminal);
        this.width      = checkIsPositive(width);
        this.height     = checkIsPositive(height);

        charBuffer  = new CharBuffer (width, height);
        colorBuffer = new ColorBuffer(width, height); 
    }

    public void setWindowBorderTop(WindowBorderLine border) {
        windowBorderTop = border;
    }

    public void setWindowBorderRight(WindowBorderLine border) {
        windowBorderRight = border;
    }

    public void setWindowBorderBottom(WindowBorderLine border) {
        windowBorderBottom = border;
    }

    public void setWindowBorderLeft(WindowBorderLine border) {
        windowBorderLeft = border;
    }
    
    public void setWindowBorderCornerTopLeft(WindowBorderCorner topLeft) {
        windowBorderCornerTopLeft = topLeft;
    }
    
    public void setWindowBorderCornerTopRight(WindowBorderCorner topRight) {
        windowBorderCornerTopRight = topRight;
    }
    
    public void setWindowBorderCornerBottomLeft(WindowBorderCorner bottomLeft) {
        windowBorderCornerBottomLeft = bottomLeft;
    }
    
    public void setWindowBorderCornerBottomRight(WindowBorderCorner bottomRight) {
        windowBorderCornerBottomRight = bottomRight;
    }

    public void moveTo(int x, int y) {
        startX = x;
        startY = y;
    }

    public boolean containsCell(int x, int y) {
        return startX <= x && x < startX + width &&
               startY <= y && y < startY + height;
    }

    public void draw() {
        for (int row = 0; row < height; ++row) {
            for (int column = 0; column < width; ++column) {
                int x = startX + column;
                int y = startY + row;
                
                System.out.println("x = " + x + ", y = " + y);
                // TODO: Uncomment?
//                if (isOutsideOfRange(x, width) ||
//                    isOutsideOfRange(y, height)) {
//                    continue;
//                }
                
                terminal.getCharacterBuffer()
                        .set(y, x, charBuffer.get(row, column));
                
                terminal.getColorBuffer()
                        .setBackgroundColor(
                                y, 
                                x, 
                                colorBuffer.getBackgroundColor(row, column));
                
                terminal.getColorBuffer()
                        .setForegroundColor(
                                y, 
                                x, 
                                colorBuffer.getForegroundColor(row, column));
            }
        }
        
        printWindowBorders();
    }
    
    public CharBuffer getCharacterBuffer() {
        return charBuffer;
    }
    
    public ColorBuffer getColorBuffer() {
        return colorBuffer;
    }
    
    public List<WindowBorderLine> getWindowBorderLineList() {
        // TODO: Sane?
        return Collections.unmodifiableList(List.of(windowBorderTop,
                                                    windowBorderRight,
                                                    windowBorderBottom,
                                                    windowBorderLeft));
    }
    
    public List<WindowBorderCorner> getWindowBorderCornerList() {
        return Collections.unmodifiableList(
                List.of(windowBorderCornerTopLeft,
                        windowBorderCornerTopRight,
                        windowBorderCornerBottomLeft,
                        windowBorderCornerBottomRight));
    }

    private void printWindowBorders() {
        printWindowBorderLines();
        printWindowBorderCorners();
    }

    private void printWindowBorderLines() {
        printWindowBorderLine(windowBorderTop);
        printWindowBorderLine(windowBorderRight);
        printWindowBorderLine(windowBorderBottom);
        printWindowBorderLine(windowBorderLeft);
    }
    
    private void printWindowBorderLine(WindowBorderLine border) {
        if (border == null) {
            return;
        }
        
        boolean isDouble = border.thickness() == DOUBLE;
        
        switch (border.position()) {
            case TOP, BOTTOM -> {
                int row = border.position() == TOP ? 0 : height - 1;
                
                char ch = isDouble
                        ? CHAR_DOUBLE_HORIZONTAL
                        : CHAR_SINGLE_HORIZONTAL;
                
                for (int column = 1; column < width - 1; ++column) {
                    paintBorderCell(row,
                                    column,
                                    ch,
                                    border.backgroundColor(),
                                    border.foregroundColor());
                }
            }
            
            case LEFT, RIGHT -> {
                int column = border.position() == LEFT 
                           ? 0
                           : width - 1;
                
                char ch = isDouble 
                        ? CHAR_DOUBLE_VERTICAL
                        : CHAR_SINGLE_VERTICAL;
                
                for (int row = 1; row < height - 1; ++row) {
                    paintBorderCell(row,
                                    column,
                                    ch,
                                    border.backgroundColor(),
                                    border.foregroundColor());
                }
            }
        }
    }

    private void printWindowBorderTop() {
        if (windowBorderTop == null) {
            return;
        }

        if (windowBorderTop.thickness() 
                == WindowBorderLine.Thickness.SINGLE) {
            
            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_SINGLE_HORIZONTAL);
                
                setBorderColors(0, x, windowBorderTop);
            }
        } else if (windowBorderTop.thickness()
                == WindowBorderLine.Thickness.DOUBLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_DOUBLE_HORIZONTAL);
                
                setBorderColors(0, x, windowBorderTop);
            }
        }
    }

    private void printWindowBorderBottom() {
        if (windowBorderBottom == null) {   
            return;
        }

        if (windowBorderBottom.thickness() 
                == WindowBorderLine.Thickness.SINGLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(height - 1, x, CHAR_SINGLE_HORIZONTAL);
                
                setBorderColors(height - 1, x, windowBorderBottom);
            }
        } else if (windowBorderBottom.thickness()
                == WindowBorderLine.Thickness.DOUBLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(height - 1, x, CHAR_DOUBLE_HORIZONTAL);
                
                setBorderColors(height - 1, x, windowBorderBottom);
            }
        }
    }

    private void printWindowBorderRight() {
        if (windowBorderRight == null) {   
            return;
        }

        if (windowBorderRight.thickness() 
                == WindowBorderLine.Thickness.SINGLE) {

            for (int y = 1; y < height - 1; ++y) {
                charBuffer.set(y, width - 1, CHAR_SINGLE_VERTICAL);
                
                setBorderColors(y, width - 1, windowBorderRight);
            }
        } else if (windowBorderRight.thickness()
                == WindowBorderLine.Thickness.DOUBLE) {

            for (int y = 1; y < height - 1; ++y) {
                charBuffer.set(y, width - 1, CHAR_DOUBLE_HORIZONTAL);
                
                setBorderColors(y, width - 1, windowBorderRight);
            }
        }
    }

    private void printWindowBorderLeft() {
        if (windowBorderLeft == null) {   
            return;
        }

        if (windowBorderLeft.thickness() 
                == WindowBorderLine.Thickness.SINGLE) {

            for (int y = 1; y < height - 1; ++y) {
                charBuffer.set(y, 0, CHAR_SINGLE_VERTICAL);
                
                setBorderColors(y, 0, windowBorderLeft);
            }
        } else if (windowBorderLeft.thickness()
                == WindowBorderLine.Thickness.DOUBLE) {

            for (int y = 1; y < height - 1; ++y) {
                charBuffer.set(y, 0, CHAR_DOUBLE_HORIZONTAL);
                
                setBorderColors(y, 0, windowBorderLeft);
            }
        }
    }

    private void printWindowBorderCorners() {
        printWindowBorderCorner(0,
                                0,
                                windowBorderTop,
                                windowBorderLeft,
                                windowBorderCornerTopLeft,
                                TOP_LEFT);
        
        printWindowBorderCorner(0,
                                width - 1,
                                windowBorderTop,
                                windowBorderRight,
                                windowBorderCornerTopRight,
                                TOP_RIGHT);
        
        printWindowBorderCorner(height - 1,
                                0,
                                windowBorderBottom,
                                windowBorderLeft,
                                windowBorderCornerBottomLeft,
                                BOTTOM_LEFT);
        
        printWindowBorderCorner(height - 1,
                                width - 1,
                                windowBorderBottom,
                                windowBorderRight,
                                windowBorderCornerBottomRight,
                                BOTTOM_RIGHT);
    }

    private void printWindowBorderCornerTopLeft() {
        if (windowBorderLeft == null && windowBorderTop == null) {
            // No corner to print.
            return;
        }

        if (windowBorderLeft != null && windowBorderTop != null) {
            charBuffer.set(0, 0, getTopLeftCornerChar());
        } else if (windowBorderLeft != null) {
            WindowBorderLine.Thickness thickness = windowBorderLeft.thickness();
            
            if (thickness == SINGLE) {
                charBuffer.set(0, 0, CHAR_SINGLE_VERTICAL);                
            } else {
                charBuffer.set(0, 0, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the top border is present:
            WindowBorderLine.Thickness thickness = windowBorderTop.thickness();
            
            if (thickness == SINGLE) {
                charBuffer.set(0, 0, CHAR_SINGLE_HORIZONTAL);                
            } else {
                charBuffer.set(0, 0, CHAR_DOUBLE_HORIZONTAL);
            }
        }
    }
    
    private void printWindowBorderCornerTopRight() {
        if (windowBorderRight == null && windowBorderTop == null) {
            // No corner to print.
            return;
        }

        if (windowBorderRight != null && windowBorderTop != null) {
            charBuffer.set(0, width - 1, getTopRightCornerChar());
        } else if (windowBorderRight != null) {
            WindowBorderLine.Thickness thickness = windowBorderRight.thickness();

            if (thickness == SINGLE) {
                charBuffer.set(0, width - 1, CHAR_SINGLE_VERTICAL);
            } else {
                charBuffer.set(0, width - 1, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the top border is present:
            WindowBorderLine.Thickness thickness = windowBorderTop.thickness();

            if (thickness == SINGLE) {
                charBuffer.set(0, width - 1, CHAR_SINGLE_HORIZONTAL);
            } else {
                charBuffer.set(0, width - 1, CHAR_DOUBLE_HORIZONTAL);
            }
        }
    }

    private void printWindowBorderCornerBottomRight() {
        if (windowBorderRight == null && windowBorderBottom == null) {
            // No corner to print.
            return;
        }

        if (windowBorderRight != null && windowBorderBottom != null) {
            charBuffer.set(height - 1,
                           width - 1,
                           getBottomRightCornerChar());
        } else if (windowBorderRight != null) {
            WindowBorderLine.Thickness thickness = windowBorderRight.thickness();

            if (thickness == SINGLE) {
                charBuffer.set(height - 1, width - 1, CHAR_SINGLE_VERTICAL);
            } else {
                charBuffer.set(height - 1, width - 1, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the bottom border is present:
            WindowBorderLine.Thickness thickness = windowBorderBottom.thickness();

            if (thickness == SINGLE) {
                charBuffer.set(height - 1, width - 1, CHAR_SINGLE_HORIZONTAL);
            } else {
                charBuffer.set(height - 1, width - 1, CHAR_DOUBLE_HORIZONTAL);
            }
        }
    }

    private void printWindowBorderCornerBottomLeft() {
        if (windowBorderLeft == null && windowBorderBottom == null) {
            // No corner to print.
            return;
        }

        if (windowBorderLeft != null && windowBorderBottom != null) {
            charBuffer.set(height - 1, 0, getBottomLeftCornerChar());
        } else if (windowBorderLeft != null) {
            WindowBorderLine.Thickness thickness = windowBorderLeft.thickness();

            if (thickness == SINGLE) {
                charBuffer.set(height - 1, 0, CHAR_SINGLE_VERTICAL);
            } else {
                charBuffer.set(height - 1, 0, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the bottom border is present:
            WindowBorderLine.Thickness thickness = windowBorderBottom.thickness();

            if (thickness == SINGLE) {
                charBuffer.set(height - 1, 0, CHAR_SINGLE_HORIZONTAL);
            } else {
                charBuffer.set(height - 1, 0, CHAR_DOUBLE_HORIZONTAL);
            }
        }
    }

    private Character getTopLeftCornerChar() {
        boolean topDouble = 
            windowBorderTop.thickness() == WindowBorderLine.Thickness.DOUBLE;

        boolean leftDouble = 
            windowBorderLeft.thickness() == WindowBorderLine.Thickness.DOUBLE;

        if (topDouble) {
            if (leftDouble) {
                return CHAR_TOP_LEFT_CORNER_DOUBLE_DOUBLE;
            } else {
                return CHAR_TOP_LEFT_CORNER_DOUBLE_SINGLE;
            }
        }  else {
            // Here, the top border has single thickness:
            if (leftDouble) {
                return CHAR_TOP_LEFT_CORNER_SINGLE_DOUBLE;
            } else {
                return CHAR_TOP_LEFT_CORNER_SINGLE_SINGLE;
            }
        }
    }
    
    private Character getTopRightCornerChar() {
        boolean topDouble =
            windowBorderTop.thickness() == WindowBorderLine.Thickness.DOUBLE;

        boolean rightDouble =
            windowBorderRight.thickness() == WindowBorderLine.Thickness.DOUBLE;

        if (topDouble) {
            if (rightDouble) {
                return CHAR_TOP_RIGHT_CORNER_DOUBLE_DOUBLE;
            } else {
                return CHAR_TOP_RIGHT_CORNER_DOUBLE_SINGLE;
            }
        } else {
            if (rightDouble) {
                return CHAR_TOP_RIGHT_CORNER_SINGLE_DOUBLE;
            } else {
                return CHAR_TOP_RIGHT_CORNER_SINGLE_SINGLE;
            }
        }
    }

    private Character getBottomRightCornerChar() {
        boolean bottomDouble =
            windowBorderBottom.thickness() == WindowBorderLine.Thickness.DOUBLE;

        boolean rightDouble =
            windowBorderRight.thickness() == WindowBorderLine.Thickness.DOUBLE;

        if (bottomDouble) {
            if (rightDouble) {
                return CHAR_BOTTOM_RIGHT_CORNER_DOUBLE_DOUBLE;
            } else {
                return CHAR_BOTTOM_RIGHT_CORNER_DOUBLE_SINGLE;
            }
        } else {
            if (rightDouble) {
                return CHAR_BOTTOM_RIGHT_CORNER_SINGLE_DOUBLE;
            } else {
                return CHAR_BOTTOM_RIGHT_CORNER_SINGLE_SINGLE;
            }
        }
    }

    private Character getBottomLeftCornerChar() {
        boolean bottomDouble =
            windowBorderBottom.thickness() == WindowBorderLine.Thickness.DOUBLE;

        boolean leftDouble =
            windowBorderLeft.thickness() == WindowBorderLine.Thickness.DOUBLE;

        if (bottomDouble) {
            if (leftDouble) {
                return CHAR_BOTTOM_LEFT_CORNER_DOUBLE_DOUBLE;
            } else {
                return CHAR_BOTTOM_LEFT_CORNER_DOUBLE_SINGLE;
            }
        } else {
            if (leftDouble) {
                return CHAR_BOTTOM_LEFT_CORNER_SINGLE_DOUBLE;
            } else {
                return CHAR_BOTTOM_LEFT_CORNER_SINGLE_SINGLE;
            }
        }
    }

    private void setBorderColors(int y, int x, WindowBorderLine windowBorder) {
        colorBuffer.setBackgroundColor(y, x, windowBorder.backgroundColor());
        colorBuffer.setForegroundColor(y, x, windowBorder.foregroundColor());
    }

    private void paintBorderCell(int    row, 
                                 int    column, 
                                 char   ch, 
                                 Color  backgroundColor,
                                 Color  foregroundColor) {
        
        int terminalRow    = startY + row;
        int terminalColumn = startX + column;
        
        terminal.getCharacterBuffer()
                .set(terminalRow, 
                     terminalColumn, 
                     ch);
        
        terminal.getColorBuffer()
                .setBackgroundColor(terminalRow, 
                                    terminalColumn, 
                                    backgroundColor);
        
        terminal.getColorBuffer()
                .setForegroundColor(terminalRow, 
                                    terminalColumn, 
                                    foregroundColor);
    }

    private void printWindowBorderCorner(
            int row, 
            int column, 
            WindowBorderLine horizontal, 
            WindowBorderLine vertical, 
            WindowBorderCorner corner,
            WindowBorderCorner.Location location) {
        
        Character ch = WindowBorderCorner.getCornerCharacter(horizontal,
                                                             vertical, 
                                                             location);
        
        if (ch == null) {
            return;
        }
        
        if (corner != null) {
            paintBorderCell(row,
                            column,
                            ch,
                            corner.backgroundColor(),
                            corner.foregroundColor());
            return;
        }
        
        WindowBorderLine colorSource = horizontal != null 
                                     ? horizontal
                                     : vertical;
        
        paintBorderCell(row,
                        column,
                        ch,
                        colorSource.backgroundColor(),
                        colorSource.foregroundColor());
    }
}
