package org.example;

import org.springframework.stereotype.Service;

@Service
public class DeliveryService {
    public void deliver() {
        System.out.println("Order is out for delivery.");
    }
}
