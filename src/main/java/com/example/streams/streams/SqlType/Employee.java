package com.example.streams.streams.SqlType;

import java.util.*;

class Employee {
    private String name;
    private int empId;
    private String department;
    private double salary;

    // Constructor
    public Employee(String name, int empId, String department, double salary) {
        this.name = name;
        this.empId = empId;
        this.department = department;
        this.salary = salary;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", empId=" + empId +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }

    public static List<Employee> employeeList() {
        // Create a list to hold Employee objects
        List<Employee> employees = new ArrayList<>();
        // Add 10 Employee objects to the list
        employees.add(new Employee("Alice", 101, "HR", 50000));
        employees.add(new Employee("Bob", 102, "IT", 60000));
        employees.add(new Employee("Charlie", 103, "Finance", 70000));
        employees.add(new Employee("David", 104, "Marketing", 55000));
        employees.add(new Employee("Eve", 105, "HR", 52000));
        employees.add(new Employee("Frank", 106, "IT", 61000));
        employees.add(new Employee("Grace", 107, "Finance", 72000));
        employees.add(new Employee("Hank", 108, "Marketing", 53000));
        employees.add(new Employee("Ivy", 109, "HR", 51000));
        employees.add(new Employee("Jack", 110, "IT", 70000));
        return employees;
}

}
