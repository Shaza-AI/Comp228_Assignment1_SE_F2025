package com.se.assignment1;

public final class LitersToGallonsConverter {
	
	 private static final double GALLON_PER_LITER = 0.264172;

	    public double convertLitersToGallons(double liters) {
	        return liters * GALLON_PER_LITER;
	    }

}
