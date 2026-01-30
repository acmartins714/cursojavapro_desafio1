package com.devsuperior.desafio1;

import com.devsuperior.desafio1.entities.Order;
import com.devsuperior.desafio1.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@SpringBootApplication
public class Desafio1Application implements CommandLineRunner {

	@Autowired
    OrderService orderService;

    public static void main(String[] args) {SpringApplication.run(Desafio1Application.class, args);}

    @Override
    public void run(String... args) throws Exception {

        Locale localeBR = new Locale("pt", "BR");
        String orderValueOut;
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance();

        // Exemplo 1
        Order order1 = new Order(1034, 150.00, 20.0);
        System.out.println("\npedido código: " + order1.getCode());
        System.out.println("valor total: " + currencyFormat.format(orderService.total(order1)));

        // Exemplo 2
        Order order2 = new Order(2282, 800.00, 10.0);
        System.out.println("\npedido código: " + order2.getCode());
        System.out.println("valor total: " + currencyFormat.format(orderService.total(order2)));

        // Exemplo 3
        Order order3 = new Order(1309, 95.90, 0.0);
        System.out.println("\npedido código: " + order3.getCode());
        System.out.println("valor total: " + currencyFormat.format(orderService.total(order3)));

    }

}
