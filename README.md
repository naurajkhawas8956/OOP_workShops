# OOP Workshops (Java)

This repository has my solutions for the Object Oriented Programming and Design workshops.
All code is written in **Java** using the **Eclipse IDE**.

| Workshop | Topic | Package | Files |
|----------|-------|---------|-------|
| Week 1 | Java basics | `week1` | `q1.java` to `Q12.java` |
| Week 2 | Inheritance and Abstraction | `week2` | `Q1.java` to `Q12.java` |
| Week 3 | Encapsulation, Polymorphism and Casting | `week3` | `Q1.java` to `Q14.java` |
---

## Week 1 - Java Basics

This was the first workshop and it is about the basics of Java programming. It has 12 small programs that help us practise printing output, using variables and data types, doing calculations, taking input from the user, and making simple classes.

In these programs I used `System.out.println` with escape characters to print quotes, data types like `int`, `double`, `char` and `String`, and arithmetic operators. I used `Scanner` to read input, `if-else` conditions (to check a triangle and to stop division by zero), `Math.sqrt` and `Math.PI`, and type casting with `(double)`. In the last two questions I made the `Book` and `Rectangle` classes with private variables, a constructor, and an overridden `toString()` method.

I made one file for each question inside the `week1` package, and each file has its own `main` method. `q1` to `q3` print text and different data types. `q4` to `q10` take input from the user and calculate triangle area (Heron's formula), square area, Celsius to Fahrenheit, simple interest, basic operations on two numbers, circle area, and total cost. `Q11` and `Q12` create objects of the `Book` and `Rectangle` classes and print them. I ran every program in Eclipse and checked the output.

---

## Week 2 - Inheritance and Abstraction

This workshop is about inheritance and abstraction in Java. It has 12 questions that show how one class can reuse the code of another class, and how abstract classes and interfaces are used to design classes in a better way.

In these programs I used the `extends` keyword to make single, multilevel, hierarchical and hybrid inheritance, and method overriding with `@Override`. I used the `super` keyword to call the parent constructor (`super()`) and the parent method (`super.start()`). I also used `abstract` classes with abstract and normal methods, `interface` with `implements`, multiple interfaces in one class to get multiple inheritance, and `default` methods in interfaces.

I made one file for each question inside the `week2` package, and each file has its own `main` method. Q1 to Q4 show the types of inheritance (Vehicle/Car, Person/Employee/Manager, Animal/Dog/Cat, and Eagle with a class and an interface). Q5 and Q6 show `super`. Q7 and Q8 use abstract classes (Shape with Circle and Rectangle, and Appliance with WashingMachine). Q9 to Q11 use interfaces and multiple interfaces (Runnable, Swimable/Flyable, Readable/Writable). Q12 solves the conflict of two default `show()` methods by overriding it and calling `A.super.show()` and `B.super.show()`. I ran every program in Eclipse and checked the output.

---
## Week 3 - Encapsulation, Polymorphism and Casting

This was the third workshop and it is about encapsulation, immutable objects, polymorphism, final, and upcasting and downcasting. It has 14 programs that use a competitor class (`XXXCompetitor`) and its child classes.

In these programs I used private fields with getters and setters, and I added validation in the setters, so the level can only be Beginner, Intermediate or Advanced and the competitor ID cannot be negative. I made an immutable `Name` class with a final class, final fields and no setters. For polymorphism I made `BeginnerCompetitor`, `IntermediateCompetitor` and `AdvancedCompetitor`, and each one overrides `getOverallScore()`. I also overloaded `getOverallScore()` to calculate an average and a weighted average. I used a final field for `competitorID` and a final method `displayRules()` in a `CompetitionRules` class.

I made one file for each question inside the `week3` package, and each file has its own `main` method. `q1` and `q2` cover encapsulation and validation, `q3` covers the immutable `Name` class, `q4` and `q5` cover overriding, overloading and runtime polymorphism, and `q6` and `q7` cover final. `q8` to `q10` use upcasting with `Competitor`, `ArcheryCompetitor`, `EsportsCompetitor` and `ShootingCompetitor`, and store them in an `ArrayList<Competitor>`. `q11` to `q13` use downcasting and `instanceof` to call child-only methods safely. `q14` catches a `ClassCastException` when a wrong downcast is done. I ran every program in Eclipse and checked the output.

---
## Week 4 - Exception Handling

This was the fourth workshop and it is about exception handling in Java. It has 25 small programs that show what happens when something goes wrong in a program, and how we can handle it so the program does not crash. It also explains the difference between an Exception and an Error, and between checked and unchecked exceptions.

In these programs I used `try`, `catch` and `finally`, multiple catch blocks, nested try-catch and multi-catch with `|`. I used `throw` to raise an exception and `throws` to pass it to the calling method. I also made custom exceptions like `InvalidAgeException`, used try-with-resources to read a file, and practised exception propagation, rethrowing and exception chaining.

I made a separate class for each question inside the `week4` package, from `Q1` to `Q25`, and one `Main` class with a single `main` method that runs all of them in order. Some questions take input from the user with `Scanner`, such as a number, marks or a filename. The file reading 
programs use `sample.txt`. I ran the program in Eclipse and checked the output.

---
## How to run the code
1. Clone this repository: `git clone https://github.com/naurajkhawas8956/OOP_workShops.git`
2. Open Eclipse and import the project (File > Import > Existing Projects into Workspace).
3. Open any question file, right click and choose **Run As > Java Application**.

## Author
Nauraj Khawas - BSc (Hons) Computer Science, Biratnagar International College (University of Wolverhampton)
