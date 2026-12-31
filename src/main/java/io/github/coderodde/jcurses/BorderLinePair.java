package io.github.coderodde.jcurses;

/**
 *
 */
public record BorderLinePair(WindowBorderLine            line1,
                             WindowBorderLine            line2,
                             WindowBorderCorner.Location intersectionLocation) {
}
