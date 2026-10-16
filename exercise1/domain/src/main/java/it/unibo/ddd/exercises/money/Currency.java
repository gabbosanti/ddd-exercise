package it.unibo.ddd.exercises.money;

//Value Object
public interface Currency {
    //Name Euro
    String getName();

    //Symbol EUR
    Character getSymbol();

    //Acronym (è una "chiave primaria")
    String getAcronym();

}
