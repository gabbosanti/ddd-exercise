package it.unibo.ddd.exercises.products;

import it.unibo.ddd.exercises.money.Money;

import java.math.BigDecimal;

//Entity
public interface Product {

    //ProductID
    ProductID getId();

    //Price
    Money getPrice();
    void setPrice(Money price); //The price may vary

    //Availability
    long getAvailability();
    void setAvailability(long availability); //The availability may vary

}
