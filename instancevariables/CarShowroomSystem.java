package com.Java_Daily_Tasks.instancevariables;

/*
A car showroom maintains details of cars. Each car has a model name and price, which are unique to them. However, the showroom name is common for all cars.

Your task: 1. Define a class Car with: A static variable showroomName (common for all cars). Two instance variables modelName and price (unique for each car). A method displayDetails() to print the car’s details.

2. In main() , update the showroom name before creating car objects.

 */

public class CarShowroomSystem {

    static String showroomName = "Raj Motors";
    String modelName;
    double price;

    public void setModel(String modelName, double price) {
        this.modelName = modelName;
        this.price = price;
    }

    public void displayCar() {
        System.out.println("Showroom Name: " + (showroomName));
        System.out.println("Model Name: "+modelName);
        System.out.println("Price: " +price);
    }

    static void main() {
        CarShowroomSystem car1 = new CarShowroomSystem();
        CarShowroomSystem car2 = new CarShowroomSystem();

        car1.setModel("BMW", 700000);
        car1.displayCar();

        System.out.println("====================================");

        car2.setModel("Ferrari", 2000000);
        car2.displayCar();
    }
}
