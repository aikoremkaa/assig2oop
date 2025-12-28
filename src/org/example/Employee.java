package org.example;

public class Employee extends Human implements IWork, IStudy {

    private String position;
    private float salary;

    public Employee(String name, int age, boolean isMale, String position, float salary) {
        super(name, age, isMale);
        this.position = position;
        this.salary = salary;
    }

    @Override
    public String getRole() {
        return "Employee";
    }

    @Override
    public void work() {
        System.out.println(name + " works as " + position);
    }

    @Override
    public float getSalary() {
        return salary;
    }

    @Override
    public void study() {
        System.out.println(name + " is learning new skills.");
    }

    @Override
    public String getMajor() {
        return "Professional development";
    }
}