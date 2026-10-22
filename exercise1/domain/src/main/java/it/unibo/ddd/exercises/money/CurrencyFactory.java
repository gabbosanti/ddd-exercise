package it.unibo.ddd.exercises.money;

import java.math.BigDecimal;

public interface CurrencyFactory {

    //Crea un value-object Currency
    Currency currency(String name, Character symbol, String acronym);

    //Crea un value-object Money
    Money money(Currency currency, BigDecimal value);



}
