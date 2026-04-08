package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {
        // Gary and bob question
        int bobSalary = 50000;
        int garySalary = 42000;
        int highestSalary = Math.max(bobSalary,garySalary);
        System.out.println("The highest salary is between Gary and Bob is $" + highestSalary);

        // vehicle prices question
        int carPrice = 10000;
        int truckPrice = 11000;
        int lesserPrice = Math.min(truckPrice,carPrice);
        System.out.println("The lesser price of the two vehicles is $" + lesserPrice);

        // area of a circle
        double radius = 7.25;
        double areaOfCircle = Math.PI * radius * radius;
        System.out.println("The area of the cirle is " + Math.round(areaOfCircle));

        // dispplay sqaure root
        double sqrtVariable = 5.0;
        System.out.println("The square root of 5 is: " + Math.sqrt(sqrtVariable));

        // display distance
        int pointX = 5;
        int pointY = 10;
        int pointA = 85;
        int pointB = 50;
        int distanceBetween = (pointY - pointX);
        int distanceApart = (pointA - pointB);
        System.out.println("The distance between point 5 and 10 is " + distanceBetween +
                " spaces, while point 85 and point 50 are " + distanceApart + " spaces apart");

        // absolute positive
        double theNumber = -3.8;
        System.out.println("The absolue positive is " + Math.abs(theNumber));

        // random number
        double randomNumber = Math.random();
        System.out.println("Random Number Generator: " + randomNumber);




    }

}
