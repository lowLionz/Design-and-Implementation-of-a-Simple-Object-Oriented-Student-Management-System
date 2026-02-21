/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.wilfred.studentsys;

/**
 *
 * @author willy
 */
abstract class Stakeholder{
    //fields
private String name;
    private int id;
    private int hrsspent;//time the individual spent engaging with the system

    //constructor
    public Stakeholder(String name, int id, int hrsspent) {
        this.name = name;
        this.id = id;
        this.hrsspent = hrsspent;
    }

    //geters
    public String getName() { return name; }
    public int getId() { return id; }
    public int getHrsspent() { return hrsspent; }

    public abstract void displaydetails(); 
}
class Student extends Stakeholder {

    private String course;
    private int marks;

    public Student(String name, int id, int hrsspent, String course, int marks) {
        super(name, id, hrsspent);
        this.course = course;
        this.marks = marks;
    }

    public String calculateGrade() {
        if (marks >= 70)
            return "A";
        else if (marks >= 60)
            return "B";
        else if (marks >= 50)
            return "C";
        else if (marks >= 40)
            return "D";
        else
            return "Fail";
    }

    @Override
    public void displaydetails() {
        System.out.println("----- Student Details -----");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Course: " + course);
        System.out.println("Hours Spent: " + getHrsspent());
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
        System.out.println("---------------------------");
    }
}
public class Studentsys {

    public static void main(String[] args) {

        Student s1 = new Student(
                "Wilfred",
                101,
                5,
                "Computer Science",
                75
        );

        // Polymorphism
        Stakeholder st = s1;

        st.displaydetails();
   
    }
}
