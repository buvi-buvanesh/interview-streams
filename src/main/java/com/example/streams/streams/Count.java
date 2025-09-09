package com.example.streams.streams;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;

public class Count {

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

        //person filter
        Count filter=new Count();

        filter.callPersonMethod();

    }

    private  void callPersonMethod() {

        List<Person>persons=Arrays.asList(new Person(1,"buvanesh","kumar"),
                new Person(2,"aruns","kumar"),
                new Person(3,"Jamir","eve"));
        persons.stream().filter(person->person.getId()>=2).forEach(System.out::println);
//        System.out.println(count);
    }
}
