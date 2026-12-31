package io.github.coderodde.textui;

/**
 *
 */
public record BorderLinePair(WindowBorderLine            line1,
                             WindowBorderLine            line2,
                             WindowBorderCorner.Location intersectionLocation) {
}
