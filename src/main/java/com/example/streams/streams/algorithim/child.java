package com.example.streams.streams.algorithim;

import java.sql.SQLException;

class parent{
    parent(){
        System.out.println ("parent");
    }
}
public class child extends parent {

    public child() {
        this(45);
    }

    public child(int age) {
        System.out.println(age);
    }


    public static void main(String[] args) {
       new child();
    }
}