package it.unibo.ddd.exercises.money.impl;

import it.unibo.ddd.exercises.money.Currency;

public record CurrencyImpl(
    String name,
    Character symbol,
    String acronym
) implements Currency {


    @Override
    public String getName() {
        return "";
    }

    @Override
    public Character getSymbol() {
        return null;
    }

    @Override
    public String getAcronym() {
        return "";
    }
}
