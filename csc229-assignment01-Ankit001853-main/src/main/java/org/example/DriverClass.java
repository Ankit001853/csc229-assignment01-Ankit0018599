package org.example;

public class DriverClass {
    public static void main(String[] args) {

        // Using default constructor
        Course c1 = new Course();

        System.out.println("Default constructor:");
        c1.display();

        // Using overloaded constructor
        Course c2 = new Course(101, "Computer Science", "CS101");

        System.out.println("\nOverloaded constructor:");
        c2.display();

        // Update values with setters
        c2.setId(202);

        c2.setName("Data Structures");

        c2.setCode("CS202");

        System.out.println("\nAfter using setters:");

        c2.display();
    }
}

//commit



