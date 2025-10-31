package edu.eci.arsw.examples.myrestaurant.beans.impl.colombia;

import org.springframework.stereotype.Service;
import edu.eci.arsw.examples.myrestaurant.model.RestaurantProduct;
import edu.eci.arsw.examples.myrestaurant.beans.TaxesCalculator;

public class StandardTaxesCalculator implements TaxesCalculator {

	@Override
	public float getProductTaxes(RestaurantProduct p) {
		return 0.16f;
	}

}
