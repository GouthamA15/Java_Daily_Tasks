package com.Java_Daily_Tasks.blc_elc.employee_salary_calculation;

public class PayrollSystem_ELC {
    static void main() {
        Employee_BLC emp1 = new Employee_BLC();
        Employee_BLC emp2 = new Employee_BLC();

        emp1.setEmployeeId(1);
        emp1.setEmployeeName("Goutham");
        emp1.setSalary(50000.556);

        emp2.setEmployeeId(2);
        emp2.setEmployeeName("Prince");
        emp2.setSalary(34000.696);
        emp2.setSalary(45000.69); //Updating salary of emp2

        System.out.println("Employee ID: "+emp1.getEmployeeId());
        System.out.println("Employee Name: "+emp1.getEmployeeName());
        System.out.println("Salary: "+emp1.getSalary());
        System.out.println("==================================================");
        System.out.println("Employee ID: "+emp2.getEmployeeId());
        System.out.println("Employee Name: "+emp2.getEmployeeName());
        System.out.println("Salary: "+emp2.getSalary());
    }
}
