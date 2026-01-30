package com.devsuperior.desafio1.services;

import com.devsuperior.desafio1.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ShippingService shippingService;

    public double total(Order order) {

        // Calculando o valor do frete
        double shippingCost = shippingService.shipment(order);
        // Calculando o valor do desconto
        double discountValue = (order.getDiscount()/100) * order.getBasic();
        // calculando o valor total do pedido
        double totalValue = order.getBasic() - discountValue + shippingCost;

        return totalValue;

    }
}
