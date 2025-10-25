package core.observer.model;

import core.observer.Producto;

public class BasicProduct implements Producto {
    private final String id;
    private final String description;
    private final double cost;

    public BasicProduct(String id, String description, double cost) {
        this.id = id;
        this.description = description;
        this.cost = cost;
    }

    @Override public String getId() { return id; }
    @Override public String getDescription() { return description; }
    @Override public double getCost() { return cost; }

    @Override
    public String toString() {
        return String.format("%s - %s (Q%.2f)", id, description, cost);
    }
}
