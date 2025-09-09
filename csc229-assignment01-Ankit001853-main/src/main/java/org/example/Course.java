package org.example;

class Course {

    // Private Data Members
    private int id;
    private String name;
    private String code;

    // Default constructor
    public Course() {
        id = 0;
        name = "Unknown";
        code = "N/A";
    }
    // Overloaded constructor with parameters
    public Course(int id, String name, String code) {
        this.id = id;
        this.name = name;
        this.code = code;
    }

    // Getter and Setter for id
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for code
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }

    // Display method to print course info
    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Code: " + code);
    }
}


 // commit



