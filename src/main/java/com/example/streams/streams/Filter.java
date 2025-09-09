package com.example.streams.streams;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;

public class Filter {

    class Person{
        private int id;
        private String name;
        private String lName;

        public Person(int id, String name, String lName) {
            this.id = id;
            this.name = name;
            this.lName = lName;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getlName() {
            return lName;
        }

        public void setlName(String lName) {
            this.lName = lName;
        }

        @Override
        public String toString() {
            return "Person{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", lName='" + lName + '\'' +
                    '}';
        }
    }
    public static void main(String[] args) {
        List<String>names= Arrays.asList("buvi","bkumar","mohan");
        names.stream().filter(name->name.startsWith("b")).toList();
        List<String>filterNames=names.stream().filter(name->name.startsWith("b")).toList();
        filterNames.forEach(System.out::println);


        //person filter
        Filter filter=new Filter();

        filter.callPersonMethod();

    }

    private  void callPersonMethod() {

        List<Person>persons=Arrays.asList(new Person(1,"buvanesh","kumar"),new Person(2,"aruns","kumar"),new Person(3,"Jamir","eve"));
         //it simply checks whether its presnet or not
        ;
//          persons=persons.stream().filter(person->person.getName().equals("arun")).toList();
//
//        persons.forEach(System.out::println);
//
//          //it will return only one person object findany
       Person one=persons.stream().filter(person->person.getlName().equals("kumar")).findAny().orElse(null);
//
        System.out.println("one"+one);

        //run filter with multiple checks

        List<Person> two=persons.stream().filter(person->person.getId()<=2||person.getName().equals("buvanesh")).toList();
//
//        System.out.println(two);

        //map with filter it converts person stream to String stream
        List<String>name=persons.stream().filter(person->person.getId()>=2).
                map(Person::getName).toList();
              var   name2=name.stream().map(String::toUpperCase).toList();
        System.out.println(name);
    }
}
