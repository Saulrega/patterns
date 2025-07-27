package patterns.structural.adapter;

import patterns.structural.adapter.example.LocalLogger;
import patterns.structural.adapter.example.LoggerAdapter;
import patterns.structural.adapter.payments.MercadoPagoAdapter;
import patterns.structural.adapter.payments.PayPalAdapter;
import patterns.structural.adapter.payments.PaymentProcessor;
import patterns.structural.adapter.payments.StripeAdapter;

/**
 * ! Patrón Adapter
 *  Permite que objetos con interfaces incompatibles trabajen juntos, también es muy
 *  util para utilizar librerías de terceros en nuestra aplicación sin depender
 *  directamente de ellas.
 *
 * * Es útil cuando se quiere reutilizar una clase que no tiene la interfaz que
 * * necesitamos o cuando queremos crear una capa de abstracción para una librería
 * * de terceros.
 *
 * https://refactoring.guru/es/design-patterns/adapter
 */
public class AdapterApp {
    public static void main(String[] args) {
//        LocalLogger logger = new LocalLogger("26-07-2025.log");

        LoggerAdapter logger = new LoggerAdapter("26-07-2025.log");

        logger.writeLog("Mensaje de un log normal");
        logger.writeWarning("Una alerta normal, información");
        logger.writeError("Algo muy malo salió por aquí");
        System.out.println("----------------");


        int paymentAmount = 100;
        PaymentProcessor paypalProcessor = new PayPalAdapter();
        PaymentProcessor stripeProcessor = new StripeAdapter();
        PaymentProcessor mercadoPagoProcessor = new MercadoPagoAdapter();

        System.out.println("Usando PayPal:");
        paypalProcessor.processPayment(paymentAmount);
        System.out.println("----------------");


        System.out.println("Usando Stripe:");
        stripeProcessor.processPayment(paymentAmount);
        System.out.println("----------------");


        System.out.println("Usando MercadoPago:");
        mercadoPagoProcessor.processPayment(paymentAmount);
        System.out.println("----------------");
    }

}
