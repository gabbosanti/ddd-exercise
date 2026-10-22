package it.unibo.ddd.exercises.money.impl;

import it.unibo.ddd.exercises.money.Currency;
import it.unibo.ddd.exercises.money.Money;

import java.math.BigDecimal;

public record MoneyImpl(
    Currency currency,
    BigDecimal value
) implements Money {

    public MoneyImpl {
        this.value = BigDecimal.stripTrailingZeros(value);
    }

    @Override
    public Currency getCurrency() {
        return this.currency;
    }

    @Override
    public BigDecimal getValue() {
        return this.value;
    }
}
