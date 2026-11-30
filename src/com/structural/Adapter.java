package com.structural;

/**
 * The Adapter Design Pattern is a structural design pattern that acts as a bridge between two incompatible interfaces,
 * allowing them to work together without modifying their existing source code
 */
public class Adapter {

    public static void main(String[] args) {
        StripeApi stripeApi = new StripeApi();
        PaymentProcessor paymentProcessor = new StripeAdapter(stripeApi);
        paymentProcessor.processPayment(100.0);
    }
}

//Java Implementation (Object Adapter)
//In Java, the Object Adapter approach—which uses composition rather than inheritance—is standard because
// Java does not support multiple class inheritance.Here is a practical example where a modern application
// expects a PaymentProcessor interface, but needs to integrate a legacy third-party StripeApi class.

//1. Define the Target Interface : What clients expect to use
interface PaymentProcessor {
    void processPayment(double amount);
}

//2. Implement the Adaptee Class : The existing class that needs to be adapted
class StripeApi {
    public void makePayment(double amount) {
        System.out.println("Processing payment of $" + amount + " through Stripe API.");
    }
}

//3. Create the Adapter Class : Implements the Target interface and holds an instance of the Adaptee
//Adapter (Bridges Target and Adaptee using composition)
class StripeAdapter implements PaymentProcessor {
    private final StripeApi stripeApi;

    public StripeAdapter(StripeApi stripeApi) {
        this.stripeApi = stripeApi;
    }

    @Override
    public void processPayment(double amount) {
        // Delegates the call to the adaptee's method
        stripeApi.makePayment(amount);
    }
}
