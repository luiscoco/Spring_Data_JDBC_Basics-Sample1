package com.example.jdbc;

import com.example.jdbc.domain.Order;
import com.example.jdbc.domain.LineItem;
import com.example.jdbc.domain.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Set;

import static java.math.BigDecimal.ZERO;

@SpringBootApplication
public class JdbcBasicsApplication {

    private static final DecimalFormat MONEY = new DecimalFormat("$#,##0.00");

    public static void main(String[] args) {
        SpringApplication.run(JdbcBasicsApplication.class, args);
    }

    @Bean
    CommandLineRunner demo(OrderRepository orders) {
        return args -> {
            orders.deleteAll();

            Order order = new Order(
                    null,
                    "Alice",
                    Set.of(
                            new LineItem(null, "Spring in Action", 1, new BigDecimal("39.90")),
                            new LineItem(null, "Spring Data JDBC Guide", 2, new BigDecimal("29.90"))
                    )
            );

            Order saved = orders.save(order);

            printSection("Saved Order");
            printOrder(saved);

            printSection("All Orders");
            orders.findAll().forEach(JdbcBasicsApplication::printOrder);

            printSection("Orders For Alice");
            orders.findByCustomer("Alice").forEach(JdbcBasicsApplication::printOrder);
        };
    }

    private static void printSection(String title) {
        String line = "-".repeat(title.length() + 8);
        System.out.println();
        System.out.println(line);
        System.out.println("--- " + title + " ---");
        System.out.println(line);
    }

    private static void printOrder(Order order) {
        BigDecimal total = order.getLineItems()
                .stream()
                .map(JdbcBasicsApplication::lineTotal)
                .reduce(ZERO, BigDecimal::add);

        System.out.printf("Order #%d for %s%n", order.getId(), order.getCustomer());
        order.getLineItems().forEach(item ->
                System.out.printf("  * %-25s x%-2d @ %8s -> %8s%n",
                        item.getProduct(),
                        item.getQuantity(),
                        formatMoney(item.getPrice()),
                        formatMoney(lineTotal(item)))
        );
        System.out.printf("  Total: %s%n", formatMoney(total));
    }

    private static BigDecimal lineTotal(LineItem item) {
        return item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
    }

    private static String formatMoney(BigDecimal value) {
        return MONEY.format(value);
    }
}
