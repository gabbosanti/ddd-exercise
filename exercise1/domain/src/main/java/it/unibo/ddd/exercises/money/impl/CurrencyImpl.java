package it.unibo.ddd.exercises.money.impl;

import it.unibo.ddd.exercises.money.Currency;

public record CurrencyImpl(
    String name,
    Character symbol,
    String acronym
) implements Currency {

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Character getSymbol() {
        return this.symbol;
    }

    @Override
    public String getAcronym() { return this.acronym; }
}
