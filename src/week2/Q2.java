package week2;

// Q2: Multilevel Inheritance (Person -> Employee -> Manager).
public class Q2 {

    // Base class: Person.
    static class Person {
        void displayInfo() {
            System.out.println("This is a person.");
        }
    }

    // Employee extends Person (level 2).
    static class Employee extends Person {
        void displayRole() {
            System.out.println("This person is an employee.");
        }
    }

    // Manager extends Employee (level 3).
    static class Manager extends Employee {
        void displayDepartment() {
            System.out.println("This employee manages the IT department.");
        }
    }

    public static void main(String[] args) {
        // Manager can use methods from Person, Employee and Manager.
        Manager manager = new Manager();
        manager.displayInfo();
        manager.displayRole();
        manager.displayDepartment();
    }
}
