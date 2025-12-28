package org.example;

public final class Student extends Human implements IStudy {

    private String major;
    private float gpa;

    public final String university = "AITU";

    public Student(String name, int age, boolean isMale, String major, float gpa) {
        super(name, age, isMale);
        this.major = major;
        this.gpa = gpa;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public void study() {
        System.out.println(name + " is studying " + major);
    }

    @Override
    public String getMajor() {
        return major;
    }

    public final void showUniversity() {
        System.out.println("University: " + university);
    }
}