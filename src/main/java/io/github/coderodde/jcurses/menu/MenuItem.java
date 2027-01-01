package io.github.coderodde.jcurses.menu;

import java.util.Objects;

/**
 *
 */
public final class MenuItem {
    
    private final String itemName;
    private final Menu   childMenu;
    
    public MenuItem(String itemName) {
        this.itemName  = Objects.requireNonNull(itemName);
        this.childMenu = null;
    }
    
    public MenuItem(String menuName, Menu childMenu) {
        this.itemName  = Objects.requireNonNull(menuName);
        this.childMenu = Objects.requireNonNull(childMenu);
    }
}
