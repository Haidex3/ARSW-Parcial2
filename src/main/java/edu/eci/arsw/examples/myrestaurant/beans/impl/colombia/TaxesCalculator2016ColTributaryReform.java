package edu.eci.arsw.examples.myrestaurant.beans.impl.colombia;

import edu.eci.arsw.examples.myrestaurant.model.RestaurantProduct;
import edu.eci.arsw.examples.myrestaurant.beans.TaxesCalculator;
import edu.eci.arsw.examples.myrestaurant.model.ProductType;
import org.springframework.stereotype.Service;


public class TaxesCalculator2016ColTributaryReform implements TaxesCalculator {

	@Override
	public float getProductTaxes(RestaurantProduct p) {
		if (p.getType()==ProductType.DRINK){
			return 0.16f;
		}
		else{
			return 0.19f;
		}
	}

}
