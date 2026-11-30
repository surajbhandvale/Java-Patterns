package com.creational;

/**
 * Builder pattern is a creational design pattern that allows for the step-by-step construction of complex objects.
 * It separates the construction of an object from its representation, allowing the same construction process to create
 * different representations.
 * e.g UserProfileBuilder, java.lang.StringBuilder, java.lang.StringBuffer
 * java.lang.StringBuilder and java.lang.StringBuffer (fluent step-by-step string construction)
 * java.net.http.HttpRequest.newBuilder() (introduced in Java 11 for configuring HTTP requests)
 * java.util.stream.Stream.Builder
 */
public class Builder {

    public static void main(String[] args) {
        //Using the builder to create a UserProfile instance
        UserProfile userProfile = new UserProfile.UserProfileBuilder("john_doe", "john.doe@example.com")
                .setAge(30)
                .setPhone("123-456-7890")
                .build();
        System.out.println(userProfile);
    }

    //Summarize in one line: Builder pattern allows for the step-by-step construction of complex objects,
    // separating the construction process from the final representation, enabling flexibility and clarity in object creation.
    //here UserProfileBuilder is the builder class that constructs the UserProfile object step by step.
}

class UserProfile {
    //Private final fields for immutability
    private final String username;
    private final int age;
    private final String email;
    private final String phone;

    // Private constructor to enforce the use of the builder
    private UserProfile(UserProfileBuilder builder) {
        this.username = builder.username;
        this.age = builder.age;
        this.email = builder.email;
        this.phone = builder.phone;
    }

    //Getters only no setters to maintain immutability
    public String getUsername() {
        return username;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "UserProfile{" +
                "username='" + username + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
    //Static nested Builder class
    public static class UserProfileBuilder {
        //required fields
        private final String username;
        private final String email;
        //optional fields with default values
        private int age = 0;
        private String phone = "";

        //builder constructor with required parameters
        public UserProfileBuilder(String username, String email) {
            this.username = username;
            this.email = email;
        }

        //setter methods for optional parameters return the builder itself for chaining
        public UserProfileBuilder setAge(int age) {
            this.age = age;
            return this;
        }

        public UserProfileBuilder setPhone(String phone) {
            this.phone = phone;
            return this;
        }

        public UserProfile build() {
            return new UserProfile(this);
        }
    }
}
