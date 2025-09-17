package com.se.assignment1;

public class MilesToKmConverter {
	
	private static final double KM_PER_MILE = 1.60934;

    public double convertMilesToKm(double miles) {
        return miles * KM_PER_MILE;
    }

}
