package it.unibo.ddd.exercises.money;

import java.math.BigDecimal;
import java.time.Instant;

public interface MoneyFactory {

    //Crea un value-object Currency
    Currency currency(String name, Character symbol, String acronym);

    //Crea un value-object Money
    Money money(Currency currency, BigDecimal value);

    //Crea un value-object ExchangeRate
    ExchangeRate exchangeRate(Currency source, Currency destination, Instant when);

}
