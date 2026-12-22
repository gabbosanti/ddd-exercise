package it.unibo.ddd.exercises.money.impl;

import it.unibo.ddd.exercises.money.Currency;
import it.unibo.ddd.exercises.money.Money;

import java.math.BigDecimal;

public record MoneyImpl(
    Currency currency,
    BigDecimal value
) implements Money {

    public MoneyImpl(Currency currency, BigDecimal value) {
        this.currency = currency;
        this.value = value.stripTrailingZeros();
    }

    @Override
    public Currency getCurrency() {
        return this.currency;
    }

    @Override
    public BigDecimal getValue() {
        return this.value;
    }

    @Override
    public Money sum(Money other) {
        if(this.currency != other.getCurrency()) {
            throw new IllegalArgumentException();
        }
        return new MoneyImpl(this.currency, this.value.add(other.getValue()));
    }
}
