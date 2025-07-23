package patterns.creational.builder.product;

import java.util.ArrayList;
import java.util.List;

public class Meal {
    private List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
    }

    public float getCost() {
        return (float) items.stream().mapToDouble(Item::price).sum();
    }

    public void showItems() {
        items.forEach(i ->
                System.out.println(i.name() + " - $" + i.price()));
    }
}

