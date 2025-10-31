/*
 * Copyright (C) 2016 Pivotal Software, Inc.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package edu.eci.arsw.examples.myrestaurant.restcontrollers;

import edu.eci.arsw.examples.myrestaurant.beans.BillCalculator;
import edu.eci.arsw.examples.myrestaurant.beans.TaxesCalculator;
import edu.eci.arsw.examples.myrestaurant.beans.impl.BasicBillCalculator;
import edu.eci.arsw.examples.myrestaurant.model.Order;
import edu.eci.arsw.examples.myrestaurant.model.ProductType;
import edu.eci.arsw.examples.myrestaurant.model.RestaurantProduct;
import edu.eci.arsw.examples.myrestaurant.services.RestaurantOrderServicesStub;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author hcadavid
 */
@RestController
@RequestMapping("/orders")
public class OrdersAPIController {

    @Autowired
    private RestaurantOrderServicesStub restaurantOrderServicesStub;
    @GetMapping
    public List<Map<String, Object>> getAllOrders() throws OrderServicesException {
        List<Map<String, Object>> response = new ArrayList<>();

        Set<Integer> tableNumbers = restaurantOrderServices.getTablesWithOrders();

        for (Integer tableNumber : tableNumbers) {
            Order order = restaurantOrderServices.getTableOrder(tableNumber);

            Map<String, Object> orderData = new HashMap<>();
            orderData.put("tableNumber", order.getTableNumber());
            orderData.put("items", order.getOrderedDishes());
            orderData.put("total", restaurantOrderServices.calculateTableBill(tableNumber));

            response.add(orderData);
        }

        return response;
    }


}
