package it.unibo.ddd.exercises.money;

import java.time.Instant;

public interface ExchangeRate {

    Currency getSource();
    Currency getDestination();
    Instant getWhen();

}
