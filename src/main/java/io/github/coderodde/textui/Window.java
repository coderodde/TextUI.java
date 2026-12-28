package io.github.coderodde.textui;

import static io.github.coderodde.textui.MiscUtils.checkIsPositive;
import static io.github.coderodde.textui.MiscUtils.isOutsideOfRange;
import static io.github.coderodde.textui.WindowBorder.Thickness.SINGLE;
import java.util.Objects;

/**
 *
 * @author rodio
 */
public class Window {

    private static final char CHAR_SINGLE_HORIZONTAL = '\u2500';
    private static final char CHAR_DOUBLE_HORIZONTAL = '\u2550';
    private static final char CHAR_SINGLE_VERTICAL   = '\u2502';
    private static final char CHAR_DOUBLE_VERTICAL   = '\u2551';

    // Top-left corners:
    private static final char CHAR_TOP_LEFT_CORNER_SINGLE_SINGLE = '\u250C'; // ┌
    private static final char CHAR_TOP_LEFT_CORNER_SINGLE_DOUBLE = '\u2553'; // ╓
    private static final char CHAR_TOP_LEFT_CORNER_DOUBLE_SINGLE = '\u2552'; // ╒
    private static final char CHAR_TOP_LEFT_CORNER_DOUBLE_DOUBLE = '\u2554'; // ╔

    // Top-right corners:
    private static final char CHAR_TOP_RIGHT_CORNER_SINGLE_SINGLE = '\u2510'; // ┐
    private static final char CHAR_TOP_RIGHT_CORNER_SINGLE_DOUBLE = '\u2556'; // ╖
    private static final char CHAR_TOP_RIGHT_CORNER_DOUBLE_SINGLE = '\u2555'; // ╕
    private static final char CHAR_TOP_RIGHT_CORNER_DOUBLE_DOUBLE = '\u2557'; // ╗

    // Bottom-left corners:
    private static final char CHAR_BOTTOM_LEFT_CORNER_SINGLE_SINGLE = '\u2514'; // └
    private static final char CHAR_BOTTOM_LEFT_CORNER_SINGLE_DOUBLE = '\u2559'; // ╙
    private static final char CHAR_BOTTOM_LEFT_CORNER_DOUBLE_SINGLE = '\u2558'; // ╘
    private static final char CHAR_BOTTOM_LEFT_CORNER_DOUBLE_DOUBLE = '\u255A'; // ╚

    // Bottom-right corners:
    private static final char CHAR_BOTTOM_RIGHT_CORNER_SINGLE_SINGLE = '\u2518'; // ┘
    private static final char CHAR_BOTTOM_RIGHT_CORNER_SINGLE_DOUBLE = '\u255C'; // ╜
    private static final char CHAR_BOTTOM_RIGHT_CORNER_DOUBLE_SINGLE = '\u255B'; // ╛
    private static final char CHAR_BOTTOM_RIGHT_CORNER_DOUBLE_DOUBLE = '\u255D'; // ╝

    private int startX;
    private int startY;
    private int height;
    private int width;

    private CharBuffer  charBuffer;
    private ColorBuffer colorBuffer;

    private WindowBorder windowBorderTop;
    private WindowBorder windowBorderRight;
    private WindowBorder windowBorderBottom;
    private WindowBorder windowBorderLeft;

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

    public void setWindowBorderTop(WindowBorder border) {
        windowBorderTop = border;
        printWindowBorders();
    }

    public void setWindowBorderRight(WindowBorder border) {
        windowBorderRight = border;
        printWindowBorders();
    }

    public void setWindowBorderBottom(WindowBorder border) {
        windowBorderBottom = border;
        printWindowBorders();
    }

    public void setWindowBorderLeft(WindowBorder border) {
        windowBorderLeft = border;
        printWindowBorders();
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
                
                if (isOutsideOfRange(x, width) ||
                    isOutsideOfRange(y, height)) {
                    continue;
                }
                
                terminal.getCharacterBuffer()
                        .set(y, x, charBuffer.get(y, x));
                
                terminal.getColorBuffer()
                        .setBackgroundColor(
                                y, 
                                x, 
                                colorBuffer.getBackgroundColor(y, x));
                
                terminal.getColorBuffer()
                        .setForegroundColor(
                                y, 
                                x, 
                                colorBuffer.getForegroundColor(y, x));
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

    private void printWindowBorders() {
        printWindowBorderLines();
        printWindowBorderCorners();
    }

    private void printWindowBorderLines() {
        printWindowBorderTop();
        printWindowBorderRight();
        printWindowBorderBottom();
        printWindowBorderLeft();
    }

    private void printWindowBorderTop() {
        if (windowBorderTop == null) {
            return;
        }

        if (windowBorderTop.thickness() 
                == WindowBorder.Thickness.SINGLE) {
            
            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_SINGLE_HORIZONTAL);
                
                setBorderColors(0, x, windowBorderTop);
            }
        } else if (windowBorderTop.thickness()
                == WindowBorder.Thickness.DOUBLE) {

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
                == WindowBorder.Thickness.SINGLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(height - 1, x, CHAR_SINGLE_HORIZONTAL);
                
                setBorderColors(height - 1, x, windowBorderBottom);
            }
        } else if (windowBorderBottom.thickness()
                == WindowBorder.Thickness.DOUBLE) {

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
                == WindowBorder.Thickness.SINGLE) {

            for (int y = 1; y < height - 1; ++y) {
                charBuffer.set(y, width - 1, CHAR_SINGLE_VERTICAL);
                
                setBorderColors(y, width - 1, windowBorderRight);
            }
        } else if (windowBorderRight.thickness()
                == WindowBorder.Thickness.DOUBLE) {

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
                == WindowBorder.Thickness.SINGLE) {

            for (int y = 1; y < height - 1; ++y) {
                charBuffer.set(y, 0, CHAR_SINGLE_VERTICAL);
                
                setBorderColors(y, 0, windowBorderLeft);
            }
        } else if (windowBorderLeft.thickness()
                == WindowBorder.Thickness.DOUBLE) {

            for (int y = 1; y < height - 1; ++y) {
                charBuffer.set(y, 0, CHAR_DOUBLE_HORIZONTAL);
                
                setBorderColors(y, 0, windowBorderLeft);
            }
        }
    }

    private void printWindowBorderCorners() {
        printWindowBorderCornerTopLeft();
        printWindowBorderCornerTopRight();
        printWindowBorderCornerBottomRight();
        printWindowBorderCornerBottomLeft();
    }

    private void printWindowBorderCornerTopLeft() {
        if (windowBorderLeft == null && windowBorderTop == null) {
            // No corner to print.
            return;
        }

        if (windowBorderLeft != null && windowBorderTop != null) {
            charBuffer.set(0, 0, getTopLeftCornerChar());
        } else if (windowBorderLeft != null) {
            WindowBorder.Thickness thickness = windowBorderLeft.thickness();
            
            if (thickness == SINGLE) {
                charBuffer.set(0, 0, CHAR_SINGLE_VERTICAL);                
            } else {
                charBuffer.set(0, 0, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the top border is present:
            WindowBorder.Thickness thickness = windowBorderTop.thickness();
            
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
            WindowBorder.Thickness thickness = windowBorderRight.thickness();

            if (thickness == SINGLE) {
                charBuffer.set(0, width - 1, CHAR_SINGLE_VERTICAL);
            } else {
                charBuffer.set(0, width - 1, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the top border is present:
            WindowBorder.Thickness thickness = windowBorderTop.thickness();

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
            WindowBorder.Thickness thickness = windowBorderRight.thickness();

            if (thickness == SINGLE) {
                charBuffer.set(height - 1, width - 1, CHAR_SINGLE_VERTICAL);
            } else {
                charBuffer.set(height - 1, width - 1, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the bottom border is present:
            WindowBorder.Thickness thickness = windowBorderBottom.thickness();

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
            WindowBorder.Thickness thickness = windowBorderLeft.thickness();

            if (thickness == SINGLE) {
                charBuffer.set(height - 1, 0, CHAR_SINGLE_VERTICAL);
            } else {
                charBuffer.set(height - 1, 0, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the bottom border is present:
            WindowBorder.Thickness thickness = windowBorderBottom.thickness();

            if (thickness == SINGLE) {
                charBuffer.set(height - 1, 0, CHAR_SINGLE_HORIZONTAL);
            } else {
                charBuffer.set(height - 1, 0, CHAR_DOUBLE_HORIZONTAL);
            }
        }
    }

    private Character getTopLeftCornerChar() {
        boolean topDouble = 
            windowBorderTop.thickness() == WindowBorder.Thickness.DOUBLE;

        boolean leftDouble = 
            windowBorderLeft.thickness() == WindowBorder.Thickness.DOUBLE;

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
            windowBorderTop.thickness() == WindowBorder.Thickness.DOUBLE;

        boolean rightDouble =
            windowBorderRight.thickness() == WindowBorder.Thickness.DOUBLE;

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
            windowBorderBottom.thickness() == WindowBorder.Thickness.DOUBLE;

        boolean rightDouble =
            windowBorderRight.thickness() == WindowBorder.Thickness.DOUBLE;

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
            windowBorderBottom.thickness() == WindowBorder.Thickness.DOUBLE;

        boolean leftDouble =
            windowBorderLeft.thickness() == WindowBorder.Thickness.DOUBLE;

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

    private void setBorderColors(int y, int x, WindowBorder windowBorder) {
        colorBuffer.setBackgroundColor(y, x, windowBorder.backgroundColor());
        colorBuffer.setForegroundColor(y, x, windowBorder.foregroundColor());
    }
}
