package io.github.coderodde.textui;

import java.util.Objects;

/**
 * 
 */
public final class WindowBorder {
    
    public enum Thickness {
        SINGLE,
        DOUBLE;
    }
    
    private final Thickness thickness;
    
    public WindowBorder(Thickness thickness) {
        this.thickness = Objects.requireNonNull(thickness);
    }
    
    public Thickness getThickness() {
        return thickness;
    }
}
