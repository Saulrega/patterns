package patterns.structural.moneypattern;

import java.math.BigDecimal;

public class App {
    public static void main(String[] args) {
        Money salary = new Money(new BigDecimal("1000.00"), "USD");
        Money bonus = new Money(new BigDecimal("250.50"), "USD");

        Money total = salary.add(bonus);
        System.out.println("Total: " + total);

        Money expense = new Money(new BigDecimal("200.00"), "USD");
        Money remaining = total.subtract(expense);
        System.out.println("Saldo restante: " + remaining);

        // Intento de operar monedas distintas
        try {
            Money euros = new Money(new BigDecimal("100.00"), "EUR");
            salary.add(euros);
        } catch (CurrencyMismatchException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
