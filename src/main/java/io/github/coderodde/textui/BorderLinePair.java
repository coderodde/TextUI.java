package io.github.coderodde.textui;

import java.util.Objects;

/**
 *
 */
public record BorderLinePair(WindowBorderLine            line1,
                             WindowBorderLine            line2,
                             WindowBorderCorner.Location intersectionLocation) {
    
    @Override
    public int hashCode() {
        return Objects.hash(line1, line2, intersectionLocation);
    }
    
    @Override
    public boolean equals(Object obj) {
        return obj instanceof BorderLinePair other 
                && line1.equals(other.line1)
                && line2.equals(other.line2)
                && intersectionLocation.equals(intersectionLocation);
    }
}
