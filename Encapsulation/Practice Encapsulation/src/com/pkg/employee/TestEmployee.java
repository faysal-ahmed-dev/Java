package com.pkg.employee;

public class TestEmployee {

    static void main(String[] args) {
        Employee employee = new Employee();

        employee.setAge(25);
        employee.setName("Jesse");
        employee.setSalary(50000);

        System.out.println(employee.getName());

        System.out.println(employee.employeeDetails());
    }
}
