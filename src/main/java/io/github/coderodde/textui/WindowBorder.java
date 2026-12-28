package io.github.coderodde.textui;

import java.util.Objects;
import javafx.scene.paint.Color;

/**
 * 
 */
public record WindowBorder(Thickness    thickness,
                           Color        backgroundColor,
                           Color        foregroundColor) {
    
    public enum Thickness {
        SINGLE,
        DOUBLE;
    }
    
    public WindowBorder {
        Objects.requireNonNull(thickness);
        Objects.requireNonNull(backgroundColor);
        Objects.requireNonNull(foregroundColor);
    }
}
