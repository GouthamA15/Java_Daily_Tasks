package com.Java_Daily_Tasks.instancevariables;

/*
 1. Define a class Faculty with:
 * A static variable universityName (shared by all faculty members).
 * Two instance variables facultyName and department (unique per faculty).
 * A method  showFacultyDetails() to print faculty details.2.

 2. In main() , update the university name before creating faculty objects.

 */

public class UniversityFacultyRecords {

    static String universityName = "Kakatiya University";
    String facultyName;
    String department;

    public void setFaculty(String facultyName, String department) {
        this.facultyName = facultyName;
        this.department = department;
    }

    public void displayCar() {
        System.out.println("University Name: " + (universityName));
        System.out.println("Faculty Name: "+facultyName);
        System.out.println("Department: " +department);
    }

    static void main() {
        universityName = "Stanford University";
        UniversityFacultyRecords f1 = new UniversityFacultyRecords();
        UniversityFacultyRecords f2 = new UniversityFacultyRecords();

        f1.setFaculty("Dr. Robert Brown", "Computer Science");
        f1.displayCar();

        System.out.println("====================================");

        f2.setFaculty("Dr. Lisa Green", "Physics");
        f2.displayCar();
    }
}
