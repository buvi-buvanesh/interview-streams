package com.example.streams.streams;

import java.util.*;

public class Reduce {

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
        Reduce filter=new Reduce();

        filter.callPersonMethod();

    }

    private  void callPersonMethod() {

        List<Person>persons=Arrays.asList(new Person(1,"buvanesh","kumar"),new Person(2,"aruns","kumar"),new Person(3,"Jamir","eve"));
       int sums= persons.stream().
               filter(person->person.getId()>=2).
               map(Person::getId).
               reduce(1,(sum,i)->sum*i);
//by referncing
        int sumss= persons.stream().
                filter(person->person.getId()>=2).
                map(Person::getId).
                reduce(0,Integer::sum);
        System.out.println(sumss);
//get all sumss
        int totalsums= persons.stream().
                map(Person::getId).
                reduce(0,Integer::sum);
        System.out.println("tot"+totalsums);


        //using reduce concat a string

        String []names={"buvanesh","kumar","edwin","john"};

        int []nums={1,2,3,4,5};

        OptionalInt totoal=Arrays.stream(nums).reduce((i, j)->i+j);

        System.out.println("OptionalInt"+ totoal.getAsInt());

        String concat=Arrays.stream(names).
                reduce(" ",(i,j)->i+" "+j);

        System.out.println("concat->  "+concat);
    }
}
