package com.example.streams.streams.SqlType;

import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.stream.Collectors;

public class GroupByEmployeeDepartment {


    public static void main(String[] args) {
        //grouping by Department count
        List<Employee>employees=Employee.employeeList();

        //fetch based on groups
     Map<String,Long> groupbydept=employees.stream().collect(Collectors.groupingBy(i->i.getDepartment(),Collectors.counting()));

        Map<String, List<Employee>> groupByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        //to fetch employee
    Map<String, Optional<Employee>> map= employees.stream()
            .collect(Collectors.groupingBy(i->i.getDepartment(),
                    Collectors.minBy((Comparator.comparingDouble(Employee::getSalary)))));

        System.out.println("mappp"+map);

        employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed());
       //to collect the group counts
        Map<String,Long> groupCountMap= employees.stream()
                .collect(Collectors.groupingBy(i->i.getDepartment(), Collectors.counting()));

        map.forEach((key, value) -> {
            System.out.println("Deparmtent: " + key + ", Name: " + value);
        });

         //Employee name start with
        List<String> userNmae= employees.stream().
                filter(i->i.getName().startsWith("F")).
                map(Employee::getName).
                collect(Collectors.toList());

        userNmae.forEach((value) -> {
            System.out.println("Name: " + value);
        });



        //fetching by group and names

        Map<String, List<String>> mapandName = employees.stream()
                .collect(Collectors.groupingBy(
                        i -> i.getDepartment(),
                        Collectors.mapping(i -> i.getName(), Collectors.toList())
                ));

        mapandName.forEach((key,value)->
                System.out.println(key+"   "+value)
        );

        //second highest filter based on department
        Map<String, Optional<Employee>> secondHighestSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()) // Sort by salary descending
                                        .skip(1)
                                        .findFirst()
                        )
                ));

        // Print the result
        secondHighestSalaryByDept.forEach((dept, employeeOpt) ->
                System.out.println(dept + ": " + employeeOpt.get().getSalary())
        );


        //How can you find the total salary paid for each department?

        Map<String, Double> totalSalary = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                     Collectors.summingDouble(Employee::getSalary)
                ));
        totalSalary.forEach((dept, employeeOpt) ->
                System.out.println(dept + " total sum salary: " + employeeOpt)
        );



        //How can you calculate the average salary for each department?

        Map<String, Double> avgTotalSalary = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ));
        totalSalary.forEach((dept, employeeOpt) ->
                System.out.println(dept + " total sum salary: " + employeeOpt)
        );

        //How can you find all employees with a salary greater than 100,000?


        List<Employee> salaryGreaterthan=employees.stream().
                filter(salry->salry.getSalary()>100000).collect(Collectors.toList());

        System.out.println("salary greater than 100000"+salaryGreaterthan);


        //How can you filter employees who belong to the "IT" department and are under the age of 23?



        List<Employee> mutlipleFilter=employees.stream().
                filter(i->i.getDepartment().equals("IT") && i.getName().equals("Jack")).
                collect(Collectors.toList());


        System.out.println("Mulitple filters"+mutlipleFilter);



      //  How can you find the highest-paid employee in the company?


       Optional< Employee> withHighSalary=employees.stream()
                 .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()) // Sort by salary descending
                .skip(1)
                .findFirst();

        System.out.println("employee with high salary "+withHighSalary.get());

           //How can you find the employee with the lowest salary in each department?
        var lowerstSalarywithEah=employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.minBy(
                        Comparator.comparingDouble(Employee::getSalary).reversed())));

        System.out.println("dept lowest salary "+lowerstSalarywithEah);


        //How can you sort the employees by their salary in descending order?
        List<Employee> descending=employees.stream().
                sorted(Comparator.comparingDouble(Employee::getSalary)).collect(Collectors.toList());

        List<Employee> ascending=employees.stream().
                sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).collect(Collectors.toList());


        System.out.println("employees with descending "+descending);

        System.out.println("employees with ascending "+ascending);


        //How can you sort employees within each department by their age?

        List<Employee> bytheirIds=employees.stream().
                sorted(Comparator.comparingInt(Employee::getEmpId).reversed()).collect(Collectors.toList());


        System.out.println("by their Ids"+bytheirIds);

       // How can you extract a list of all unique departments from the employee list?

        Set<String> uniqueDepartment=employees.stream().
                map(Employee::getDepartment).collect(Collectors.toSet());

        System.out.println("fetching unique depatemnt "+ uniqueDepartment);


        //How can you create a new list of employees' names along with their department in the format: Name - Department?


        List<String> combined=employees.stream().
                map(i->i.getName()+"-"+i.getDepartment()).collect(Collectors.toList());

        System.out.println("comibned format"+combined);

    }
}
