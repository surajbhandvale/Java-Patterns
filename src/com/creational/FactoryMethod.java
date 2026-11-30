package com.creational;

/**
 * Factory Method pattern is a creational design pattern that provides an interface for creating objects in a superclass,
 * but allows subclasses to alter the type of objects that will be created.
 * It promotes loose coupling by eliminating the need to bind application-specific classes into the code.
 * e.g. java.util.Calendar.getInstance(), java.sql.DriverManager.getConnection(), java.util.ResourceBundle.getBundle()
 */
public class FactoryMethod {

    public static void main(String[] args) {
        // Using the factory method to create different types of notifications
        NotificationFactory emailFactory = new EmailNotificationFactory();
        emailFactory.sendAlert();

        NotificationFactory smsFactory = new SMSNotificationFactory();
        smsFactory.sendAlert();

        NotificationFactory pushFactory = new PushNotificationFactory();
        pushFactory.sendAlert();
    }

    //Summarize in one line: Factory Method pattern allows subclasses to decide which class to instantiate,
    // promoting loose coupling and flexibility in object creation.
    //here subclasses are EmailNotificationFactory, SMSNotificationFactory, and PushNotificationFactory
    // which decide which Notification class to instantiate.
}

// 1. Product Interface
interface Notification {
    void notifyUser();
}

// 2. Concrete Products
class EmailNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an Email notification");
    }
}

class SMSNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an SMS notification");
    }
}

class PushNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending a Push notification");
    }
}

// 3. Creator Abstract Class
abstract class NotificationFactory {
    public abstract Notification createNotification();

    public void sendAlert() {
        Notification notification = createNotification();
        notification.notifyUser();
    }
}

// 4. Concrete Creators
class EmailNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}

class SMSNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new SMSNotification();
    }
}

class PushNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new PushNotification();
    }
}
