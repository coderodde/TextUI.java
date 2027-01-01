package io.github.coderodde.jcurses.menu;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 */
public final class MenuBar {
    
    private final List<Menu> menuList = new ArrayList<>();
    
    public void addMenu(Menu menu) {
        if (menuList.contains(Objects.requireNonNull(menu))) {
            return;
        }
        
        menuList.add(menu);
    }
}
