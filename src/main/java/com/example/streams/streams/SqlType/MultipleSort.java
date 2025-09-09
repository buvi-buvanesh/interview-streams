package com.example.streams.streams.SqlType;

import java.util.Comparator;
import java.util.List;

public class MultipleSort {

    public static void main(String[] args) {
        List<Employee>employees=Employee.employeeList();

        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary)
                        .thenComparing(Employee::getName))
                .forEach(System.out::println);
    }
}
