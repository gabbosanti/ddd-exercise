package it.unibo.ddd.exercises.products.impl;

import it.unibo.ddd.exercises.money.Money;
import it.unibo.ddd.exercises.products.Product;
import it.unibo.ddd.exercises.products.ProductID;

public class ProductImpl implements Product {

    @Override
    public ProductID getId() {
        return null;
    }

    @Override
    public Money getPrice() {
        return null;
    }

    @Override
    public void setPrice(Money price) {

    }

    @Override
    public long getAvailability() {
        return 0;
    }

    @Override
    public void setAvailability(long availability) {

    }
}
