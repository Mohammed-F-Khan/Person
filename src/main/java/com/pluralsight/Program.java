package com.pluralsight.streams;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {


        List<com.pluralsight.streams.Person> people = new ArrayList<>();


        people.add(new com.pluralsight.streams.Person("John", "Smith", 25));
        people.add(new com.pluralsight.streams.Person("Emma", "Johnson", 32));
        people.add(new com.pluralsight.streams.Person("Michael", "Williams", 45));
        people.add(new com.pluralsight.streams.Person("Sarah", "Brown", 28));
        people.add(new com.pluralsight.streams.Person("David", "Jones", 51));
        people.add(new com.pluralsight.streams.Person("Emily", "Garcia", 19));
        people.add(new com.pluralsight.streams.Person("James", "Martinez", 37));
        people.add(new com.pluralsight.streams.Person("Jessica", "Davis", 42));
        people.add(new com.pluralsight.streams.Person("Robert", "Rodriguez", 29));
        people.add(new com.pluralsight.streams.Person("Lisa", "Wilson", 34));


        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a name to search: ");
        String searchName = scanner.nextLine();


        List<com.pluralsight.streams.Person> matches = new ArrayList<>();


        for (com.pluralsight.streams.Person person : people) {

            if (person.getFirstName().equalsIgnoreCase(searchName) ||
                    person.getLastName().equalsIgnoreCase(searchName)) {

                matches.add(person);
            }
        }


        System.out.println("\nMatching people:");

        for (com.pluralsight.streams.Person person : matches) {

            System.out.println(person.getFirstName() + " " + person.getLastName());
        }




        int totalAge = 0;


        for (com.pluralsight.streams.Person person : people) {
            totalAge += person.getAge();
        }



        double averageAge = (double) totalAge / people.size();


        System.out.println("\nAverage age: " + averageAge);


        int oldestAge = people.get(0).getAge();


        for (com.pluralsight.streams.Person person : people) {

            if (person.getAge() > oldestAge) {

                oldestAge = person.getAge();
            }
        }


        System.out.println("Oldest person's age: " + oldestAge);


        int youngestAge = people.get(0).getAge();


        for (com.pluralsight.streams.Person person : people) {

            if (person.getAge() < youngestAge) {

                youngestAge = person.getAge();
            }
        }


        System.out.println("Youngest person's age: " + youngestAge);


        scanner.close();
    }
}