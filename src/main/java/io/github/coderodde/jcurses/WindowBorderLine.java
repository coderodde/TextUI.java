package io.github.coderodde.jcurses;

import java.util.Objects;
import javafx.scene.paint.Color;

/**
 * 
 */
public record WindowBorderLine(Position     position,
                               Thickness    thickness,
                               Color        backgroundColor,
                               Color        foregroundColor) {
    public enum Position {
        TOP,
        RIGHT,
        BOTTOM,
        LEFT;
    }
    
    public enum Thickness {
        SINGLE,
        DOUBLE;
    }
    
    public WindowBorderLine {
        Objects.requireNonNull(thickness);
        Objects.requireNonNull(backgroundColor);
        Objects.requireNonNull(foregroundColor);
    }
    
    @Override
    public boolean equals(Object obj) {
        return obj instanceof WindowBorderLine other
                && position  == other.position
                && thickness == other.thickness
                && backgroundColor().equals(other.backgroundColor())
                && foregroundColor().equals(other.foregroundColor());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(position,
                            thickness,
                            backgroundColor,
                            foregroundColor);
    }
}
