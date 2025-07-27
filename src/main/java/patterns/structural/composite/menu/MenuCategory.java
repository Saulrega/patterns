package patterns.structural.composite.menu;

import java.util.ArrayList;

public class MenuCategory implements MenuComponent {

    private String name;
    private ArrayList<MenuComponent> items = new ArrayList<>();

    public MenuCategory(String name) {
        this.name = name;
    }

    @Override
    public void showDetails(String indent) {
        System.out.println(indent + "+ " + this.name);
        this.items.forEach(item -> item.showDetails(indent + " "));
    }

    public void add(MenuComponent item){
        this.items.add(item);
    }

    public void add(ArrayList<MenuComponent> items){
        this.items.addAll(items);
    }
}
