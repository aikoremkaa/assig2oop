package org.example;

public abstract class Human {

    protected String name;
    protected int age;
    protected boolean isMale;

    public Human(String name, int age, boolean isMale) {
        this.name = name;
        this.age = age;
        this.isMale = isMale;
    }

    public abstract String getRole();

    public void introduce() {
        System.out.println("Hi, my name is " + name + ", I am " + age + " years old.");
    }
}