package io.github.coderodde.textui;

import static io.github.coderodde.textui.MiscUtils.checkIsPositive;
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
    }

    public void setWindowBorderRight(WindowBorder border) {
        windowBorderRight = border;
    }

    public void setWindowBorderBottom(WindowBorder border) {
        windowBorderBottom = border;
    }

    public void setWindowBorderLeft(WindowBorder border) {
        windowBorderLeft = border;
    }

    public void moveTo(int x, int y) {
        startX = x;
        startY = y;
    }

    public boolean containsCell(int x, int y) {
        return startX <= x && x < startX + width &&
               startY <= y && y < startY + height;
    }

    public void paint() {
        var gc = terminal.getGraphicsContext();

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

        if (windowBorderTop.getThickness() 
                == WindowBorder.Thickness.SINGLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_SINGLE_HORIZONTAL);
            }
        } else if (windowBorderTop.getThickness()
                == WindowBorder.Thickness.DOUBLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_DOUBLE_HORIZONTAL);
            }
        }
    }

    private void printWindowBorderBottom() {
        if (windowBorderBottom == null) {   
            return;
        }

        if (windowBorderBottom.getThickness() 
                == WindowBorder.Thickness.SINGLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_SINGLE_HORIZONTAL);
            }
        } else if (windowBorderBottom.getThickness()
                == WindowBorder.Thickness.DOUBLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_DOUBLE_HORIZONTAL);
            }
        }
    }

    private void printWindowBorderRight() {
        if (windowBorderRight == null) {   
            return;
        }

        if (windowBorderRight.getThickness() 
                == WindowBorder.Thickness.SINGLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_SINGLE_VERTICAL);
            }
        } else if (windowBorderRight.getThickness()
                == WindowBorder.Thickness.DOUBLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_DOUBLE_HORIZONTAL);
            }
        }
    }

    private void printWindowBorderLeft() {
        if (windowBorderLeft == null) {   
            return;
        }

        if (windowBorderLeft.getThickness() 
                == WindowBorder.Thickness.SINGLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_SINGLE_VERTICAL);
            }
        } else if (windowBorderLeft.getThickness()
                == WindowBorder.Thickness.DOUBLE) {

            for (int x = 1; x < width - 1; ++x) {
                charBuffer.set(0, x, CHAR_DOUBLE_HORIZONTAL);
            }
        }
    }

    private void printWindowBorderCorners() {
        printWindowBorderCornerTopLeft();
        // I need the 3 following methods:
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
            WindowBorder.Thickness thickness = windowBorderLeft.getThickness();
            
            if (thickness == SINGLE) {
                charBuffer.set(0, 0, CHAR_SINGLE_VERTICAL);                
            } else {
                charBuffer.set(0, 0, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the top border is present:
            WindowBorder.Thickness thickness = windowBorderTop.getThickness();
            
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
            WindowBorder.Thickness thickness = windowBorderRight.getThickness();

            if (thickness == SINGLE) {
                charBuffer.set(0, width - 1, CHAR_SINGLE_VERTICAL);
            } else {
                charBuffer.set(0, width - 1, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the top border is present:
            WindowBorder.Thickness thickness = windowBorderTop.getThickness();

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
            WindowBorder.Thickness thickness = windowBorderRight.getThickness();

            if (thickness == SINGLE) {
                charBuffer.set(height - 1, width - 1, CHAR_SINGLE_VERTICAL);
            } else {
                charBuffer.set(height - 1, width - 1, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the bottom border is present:
            WindowBorder.Thickness thickness = windowBorderBottom.getThickness();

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
            WindowBorder.Thickness thickness = windowBorderLeft.getThickness();

            if (thickness == SINGLE) {
                charBuffer.set(height - 1, 0, CHAR_SINGLE_VERTICAL);
            } else {
                charBuffer.set(height - 1, 0, CHAR_DOUBLE_VERTICAL);
            }
        } else {
            // Only the bottom border is present:
            WindowBorder.Thickness thickness = windowBorderBottom.getThickness();

            if (thickness == SINGLE) {
                charBuffer.set(height - 1, 0, CHAR_SINGLE_HORIZONTAL);
            } else {
                charBuffer.set(height - 1, 0, CHAR_DOUBLE_HORIZONTAL);
            }
        }
    }

    private Character getTopLeftCornerChar() {
        boolean topDouble = 
            windowBorderTop.getThickness() == WindowBorder.Thickness.DOUBLE;

        boolean leftDouble = 
            windowBorderLeft.getThickness() == WindowBorder.Thickness.DOUBLE;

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
            windowBorderTop.getThickness() == WindowBorder.Thickness.DOUBLE;

        boolean rightDouble =
            windowBorderRight.getThickness() == WindowBorder.Thickness.DOUBLE;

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
            windowBorderBottom.getThickness() == WindowBorder.Thickness.DOUBLE;

        boolean rightDouble =
            windowBorderRight.getThickness() == WindowBorder.Thickness.DOUBLE;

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
            windowBorderBottom.getThickness() == WindowBorder.Thickness.DOUBLE;

        boolean leftDouble =
            windowBorderLeft.getThickness() == WindowBorder.Thickness.DOUBLE;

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
}
