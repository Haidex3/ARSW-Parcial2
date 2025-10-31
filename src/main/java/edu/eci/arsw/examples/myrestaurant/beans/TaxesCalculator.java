package edu.eci.arsw.examples.myrestaurant.beans;

import edu.eci.arsw.examples.myrestaurant.model.RestaurantProduct;

public interface TaxesCalculator {

	public float getProductTaxes(RestaurantProduct p);
	
}
