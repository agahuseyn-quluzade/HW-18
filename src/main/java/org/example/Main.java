package org.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            Car car = context.getBean(Car.class);
            car.drive();

            OrderService orderService = context.getBean(OrderService.class);
            orderService.processOrder();
        }
    }
}
