package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamProof {

    public  static void main(String[] args) {
        System.out.println("Hello World");

        List<String> departments = Arrays.asList("HR", "Finance", "IT", "Marketing");

        //departments.stream().forEach(department -> System.out.println("Department: " + department));
        //System.out.println("--------------");
        //departments.stream().forEach(department -> System.out.println("++Department: " + department));

        System.out.println("--------------");
        Stream<String> departmentStream = departments.stream();

        departmentStream.forEach(department -> System.out.println("Stream Department: " + department));
        System.out.println("--------------");
        departmentStream.forEach(department -> System.out.println("Stream Department: " + department));

    }
}
