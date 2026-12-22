package it.unibo.ddd.exercises.money;

import java.math.BigDecimal;

//Value Object
public interface Money {
    //Currency
    Currency getCurrency();

    //Decimal value
    BigDecimal getValue();

    //Sum Money to another
    Money sum(Money other);

}
