package it.unibo.ddd.exercises.money;

import it.unibo.ddd.exercises.money.impl.MoneyFactoryImpl;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

// Remove @Disabled once the types under test exist (cf. step 2 of exercise1/walkthrough.md)
//@Disabled("TODO: not implemented yet")
class MoneyTest {

    private final MoneyFactory factory = new MoneyFactoryImpl();

    @Test
    void equalAmountsAreEqual() {
        // DONE: 10.5 EUR equals 10.50 EUR, but not 10.50 USD
        Currency euro = factory.currency("Euro", '€', "EUR");
        Currency usDollar = factory.currency("US Dollar", '$', "USD");

        BigDecimal euroValue1 = new BigDecimal("10.50");
        BigDecimal euroValue2 = new BigDecimal("10.5");
        BigDecimal usDollarValue = new BigDecimal("10.5");

        Money m1 = factory.money(euro, euroValue1);
        Money m2 = factory.money(euro, euroValue2);
        Money m3 = factory.money(usDollar, usDollarValue);

        assertEquals(m1, m2);
        assertNotEquals(m1, m3);

    }

    @Test
    void operationsReturnNewValues() {
        // DONE : summing or multiplying returns a new value, leaving the original one unchanged
        Currency euro = factory.currency("Euro", '€', "EUR");

        BigDecimal euroValue1 = new BigDecimal("10.50");
        BigDecimal euroValue2 = new BigDecimal("9.5");
        BigDecimal sumValue = new BigDecimal("20");

        Money m1 = factory.money(euro, euroValue1);
        Money m2 = factory.money(euro, euroValue2);
        Money m3 = m1.sum(m2);
        Money sumMoney = factory.money(euro, sumValue);

        assertEquals(m3, sumMoney);
        assertNotEquals(m1, m3);

    }

    @Test
    void cannotSumDifferentCurrencies() {
        Currency euro = factory.currency("Euro", '€', "EUR");
        Currency usDollar = factory.currency("US Dollar", '$', "USD");

        BigDecimal euroValue = new BigDecimal("10.50");
        BigDecimal usDollarValue = new BigDecimal("10.5");

        Money m1 = factory.money(euro, euroValue);
        Money m2 = factory.money(usDollar, usDollarValue);

        assertThrows(IllegalArgumentException.class, () -> m1.sum(m2));
    }

    @Test
    @Disabled
    void exchangeRatesConvertFromSourceToDestination() {
        // TODO: a EUR to USD rate converts EUR amounts, and rejects USD ones
        fail("TODO");
    }
}
