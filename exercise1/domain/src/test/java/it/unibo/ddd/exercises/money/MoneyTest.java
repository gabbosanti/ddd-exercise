package it.unibo.ddd.exercises.money;

import it.unibo.ddd.exercises.money.impl.CurrencyFactoryImpl;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Remove @Disabled once the types under test exist (cf. step 2 of exercise1/walkthrough.md)
@Disabled("TODO: not implemented yet")
class MoneyTest {

    private final CurrencyFactory factory = new CurrencyFactoryImpl();

    @Test
    void equalAmountsAreEqual() {
        // TODO: 10.5 EUR equals 10.50 EUR, but not 10.50 USD
        Currency c1 = factory.currency("10.5", '€', "EUR");
        Currency c2 = factory.currency("10.50", '€', "EUR");
        Currency c3 = factory.currency("10.50", '$', "USD");

        assertEquals(c1, c2);
        assertNotEquals(c1, c3);
    }

    @Test
    @Disabled
    void operationsReturnNewValues() {
        // TODO: summing or multiplying returns a new value, leaving the original one unchanged
        fail("TODO");
    }

    @Test
    @Disabled
    void cannotSumDifferentCurrencies() {
        // TODO: summing EUR and USD fails
        fail("TODO");
    }

    @Test
    @Disabled
    void exchangeRatesConvertFromSourceToDestination() {
        // TODO: a EUR to USD rate converts EUR amounts, and rejects USD ones
        fail("TODO");
    }
}
