package it.unibo.ddd.exercises.money.impl;

import it.unibo.ddd.exercises.money.Currency;
import it.unibo.ddd.exercises.money.ExchangeRate;
import it.unibo.ddd.exercises.money.MoneyFactory;
import it.unibo.ddd.exercises.money.Money;

import java.math.BigDecimal;
import java.time.Instant;

public class MoneyFactoryImpl implements MoneyFactory {

    @Override
    public Currency currency(String name, Character symbol, String acronym) {
        return new CurrencyImpl(name, symbol, acronym);
    }

    @Override
    public Money money(Currency currency, BigDecimal value) {
        return new MoneyImpl(currency, value);
    }

    @Override
    public ExchangeRate exchangeRate(Currency source, Currency destination, Instant when) {
        return new ExchangeRateImpl(source, destination, when);

    }


}
