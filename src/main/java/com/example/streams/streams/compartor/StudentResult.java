package com.example.streams.streams.compartor;

import com.example.streams.streams.Student;

import java.util.Comparator;

class student {
     private int id;
     private String name;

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

     public student(int id,String name){
         this.id=id;
         this.name=name;
     }

     @Override
     public String toString() {
         return super.toString();
     }
 }

 public class StudentResult{
     public static void main(String[] args) {

         Comparator<Student> studentComparator= new Comparator<Student>() {
             @Override
             public int compare(Student o1, Student o2) {
                 return o1.getId()>o2.getId()?-1:1;
             }
         };


         Comparator<Student>studentComparator1=(a,b)->{return a.getId()>b.getId()?1:-1;};

     }
 }
