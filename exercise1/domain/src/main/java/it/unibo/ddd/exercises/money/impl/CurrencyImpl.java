package it.unibo.ddd.exercises.money.impl;

import it.unibo.ddd.exercises.money.Currency;

public record CurrencyImpl(
    String name,
    Character symbol,
    String acronym
) implements Currency {


}
