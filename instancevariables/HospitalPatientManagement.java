package com.Java_Daily_Tasks.instancevariables;

/*
A hospital maintains records of patients. Each patient has a name and age, but all patients are treated at the same hospital. Your task:

1. Define a class Patient with:
* A static variable hospitalName (shared by all patients).
* Two instance variables patientName and age
* A method printDetails() to display patient details.

2. In main() , update the hospital name before creating patient objects.

 */

public class HospitalPatientManagement {

    static String hospitalName = "Warangal Hospital";
    String patientName;
    int age;

    public void setPatient(String patientName, int age) {
        this.patientName = patientName;
        this.age = age;
    }

    public void printDetails() {
        System.out.println("Showroom Name: " + (hospitalName));
        System.out.println("Patient Name: "+patientName);
        System.out.println("Age: " +age);
    }

    static void main() {
        hospitalName = "City care hospital";
        HospitalPatientManagement patient1 = new HospitalPatientManagement();
        HospitalPatientManagement patient2 = new HospitalPatientManagement();

        patient1.setPatient("John Doe", 22);
        patient1.printDetails();

        System.out.println("====================================");

        patient2.setPatient("Emma watson", 30);
        patient2.printDetails();
    }
}
