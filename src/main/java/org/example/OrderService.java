package org.example;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final PaymentService paymentService;
    private final DeliveryService deliveryService;

    public OrderService(PaymentService paymentService, DeliveryService deliveryService) {
        this.paymentService = paymentService;
        this.deliveryService = deliveryService;
    }

    public void processOrder() {
        System.out.println("Processing order.");
        paymentService.pay();
        deliveryService.deliver();
        System.out.println("Order processed.");
    }
}
