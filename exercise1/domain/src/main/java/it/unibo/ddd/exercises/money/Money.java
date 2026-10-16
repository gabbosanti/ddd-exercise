package it.unibo.ddd.exercises.money;

import java.math.BigDecimal;

//Value Object
//Due istanze sono "intercambiabili"
//Money m1 = (2 EUR) è uguale a Money m2 = (2 EUR)
public interface Money {
    //Currency
    Currency getCurrency();

    //Decimal value
    BigDecimal getValue();
}
