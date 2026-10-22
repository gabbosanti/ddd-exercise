package it.unibo.ddd.exercises.money.impl;

import it.unibo.ddd.exercises.money.Currency;
import it.unibo.ddd.exercises.money.CurrencyFactory;
import it.unibo.ddd.exercises.money.Money;

import java.math.BigDecimal;

public class CurrencyFactoryImpl implements CurrencyFactory {

    @Override
    public Currency currency(String name, Character symbol, String acronym) {
        return new CurrencyImpl(name, symbol, acronym);
    }

    @Override
    public Money money(Currency currency, BigDecimal value) {
        return new MoneyImpl(currency, value);
    }
}
