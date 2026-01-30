package com.devsuperior.desafio1.services;

import com.devsuperior.desafio1.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    public double shipment(Order order) {

        double shipment = 0;

        if (order.getBasic() < 100.0) {
            shipment = 20.00;
        } else if (order.getBasic() >= 100.0 && order.getBasic() <= 200.0) {
            shipment = 12.00;
        } else {
            shipment = 0.00;
        }

        return shipment;
    }
}
