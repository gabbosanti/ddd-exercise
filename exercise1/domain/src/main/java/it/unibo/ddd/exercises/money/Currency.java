package it.unibo.ddd.exercises.money;

//Value Object
public interface Currency {
    //Name (es. Euro)
    String getName();

    //Symbol (es. £)
    Character getSymbol();

    //Acronym (es. EUR)
    String getAcronym();

}
