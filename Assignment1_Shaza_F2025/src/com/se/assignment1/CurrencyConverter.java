package com.se.assignment1;

public class CurrencyConverter {
	
	private static final double EXCHANGE_RATE_CAD_TO_USD = 0.73;

    public double convertCadToUsd(double cad) {
        return cad * EXCHANGE_RATE_CAD_TO_USD;
    }

}
