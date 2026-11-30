package com.structural;

/*
 * Proxy Design Pattern
 * The Proxy pattern provides a surrogate or placeholder for another object to control access to it.
 * It is used to create a representative object that controls access to another object, which may be remote,
 * expensive to create, or in need of security.
 *
 * Key Components:
 * 1. Subject: An interface that defines the common operations for RealSubject and Proxy.
 * 2. RealSubject: The actual object that the proxy represents.
 * 3. Proxy: The class that implements the Subject interface and controls access to the RealSubject.
 *
 * Example Use Cases:
 * - Virtual Proxy: Delays the creation and initialization of expensive objects until they are actually needed.
 * - Remote Proxy: Represents an object in a different address space (e.g., on a different machine).
 * - Protection Proxy: Controls access to the real object based on access rights.
 */
public class Proxy {

    public static void main(String[] args) {
        Image image = new ImageProxy("test_image.jpg");
        // Image will be loaded from disk only when display is called
        image.display(); // Loading and displaying the image
        image.display(); // Displaying the image without loading again
    }
}

// 1. Subject Interface
interface Image {
    void display();
}

// 2. RealSubject (Expensive object to create)

class RealImage implements Image {
    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Loading " + filename);
    }

    @Override
    public void display() {
        System.out.println("Displaying " + filename);
    }
}

// 3. Proxy (Controls access and handles lazy initialization)

class ImageProxy implements Image {
    private RealImage realImage;
    private String filename;

    public ImageProxy(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename); // Instantiated only on demand
        }
        realImage.display();
    }
}