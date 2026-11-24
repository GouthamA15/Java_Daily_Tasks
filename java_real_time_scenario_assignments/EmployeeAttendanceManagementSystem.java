package com.Java_Daily_Tasks.java_real_time_scenario_assignments;

class Attendance extends Employee {
    int totalWorkingDays = 30;
    int presentDays;
    int absentDays;
    int perDaySalary = 1000;
    double payableSalary;

    Attendance(int empId, String name, double salary, int presentDays) {
        super(empId, name, salary);
        this.presentDays = presentDays;
        this.absentDays = totalWorkingDays - presentDays;

        if(presentDays > absentDays)
            System.out.println("Invalid Data");

        this.payableSalary = this.netSalary - (perDaySalary * absentDays);
    }

    public void displayEmployeeDetails() {

        super.displayEmployeeDetails();
        System.out.println("Payable Salary: "+this.payableSalary);

        if(presentDays < 15)
            System.out.println("Low Attendance");
        else if(presentDays < 25)
            System.out.println("Average Attendance");
        else
            System.out.println("Good Attendance");
    }



}

public class EmployeeAttendanceManagementSystem {
    static void main() {
        Attendance emp1 = new Attendance(101, "Goutham", 30000, 25);

        emp1.displayEmployeeDetails();
    }
}
