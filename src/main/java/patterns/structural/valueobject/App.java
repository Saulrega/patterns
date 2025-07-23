package patterns.structural.valueobject;

import java.math.BigDecimal;

public class App {
    public static void main(String[] args) {
        Money m1 = new Money(new BigDecimal("100.00"), "USD");
        Money m2 = new Money(new BigDecimal("100.00"), "USD");
        Money m3 = new Money(new BigDecimal("200.00"), "USD");

        System.out.println("m1 equals m2: " + m1.equals(m2)); // true
        System.out.println("m1 equals m3: " + m1.equals(m3)); // false

        Money total = m1.add(m3);
        System.out.println("Total: " + total);
    }
}
