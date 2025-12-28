package org.example;

public class Main {
    public static void main(String[] args) {

        // Polymorphism examples
        Human h1 = new Student("Janna", 20, false, "Manager", 3.8f);
        Human h2 = new Employee("Aybek", 33, true, "Developer", 1500f);

        IStudy s1 = new Student("Aiki", 19, false, "Design", 3.5f);
        IWork w1 = new Employee("Arsen", 26, true, "IT", 2000f);

        // Method usage
        h1.introduce();
        System.out.println(h1.getRole());

        h2.introduce();
        System.out.println(h2.getRole());

        s1.study();
        w1.work();
    }
}