package com.example.streams.streams.DSimplementation.Linked;

public class Main {

    public static void main(String[] args) {
        LinkedList list=new LinkedList(4);
//        list.print();
//        list.head();
//        list.tail();
//        list.length();
        list.append(5);
        list.append(9);
        list.append(8);
        list.append(10);
        list.append(20);
        list.print();
        list.swappingNumber();
        list.print();
//        System.out.println( list.removeLast().getValue());
//        System.out.println(list.removeFirst().getValue());
    }
}
