package domain;

import java.util.*;

public class Restaurant {
    private int id;
    private String name;
    private Map<Integer, MenuItem> menu = new HashMap<>();

    public Restaurant(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addMenuItem(MenuItem item) {
        menu.put(item.getId(), item);
    }

    public MenuItem getMenuItemById(int id) {
        return menu.get(id);
    }

    public Map<Integer, MenuItem> getMenu() {
        return menu;
    }

    public int getId() { return id; }
    public String getName() { return name; }
}

