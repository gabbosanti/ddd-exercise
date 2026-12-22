package it.unibo.ddd.exercises.money.impl;

import it.unibo.ddd.exercises.money.Currency;
import it.unibo.ddd.exercises.money.ExchangeRate;

import java.time.Instant;

record ExchangeRateImpl(
        Currency source,
        Currency destination,
        Instant when
) implements ExchangeRate {

    @Override
    public Currency getSource() {
        return this.source;
    }

    @Override
    public Currency getDestination() {
        return this.destination;
    }

    @Override
    public Instant getWhen() {
        return this.when;
    }
}
