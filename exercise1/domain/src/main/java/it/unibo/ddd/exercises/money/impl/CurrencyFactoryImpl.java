package it.unibo.ddd.exercises.money.impl;

import it.unibo.ddd.exercises.money.Currency;
import it.unibo.ddd.exercises.money.CurrencyFactory;

public class CurrencyFactoryImpl implements CurrencyFactory {

    @Override
    public Currency currency(String name, Character symbol, String acronym) {
        return new CurrencyImpl(name, symbol, acronym);
    }
}
