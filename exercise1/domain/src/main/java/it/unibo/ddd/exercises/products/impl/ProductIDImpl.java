package it.unibo.ddd.exercises.products.impl;

import it.unibo.ddd.exercises.products.ProductID;

public record ProductIDImpl (
        String name,
        String type
) implements ProductID {

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getType() {
        return this.type;
    }
}
