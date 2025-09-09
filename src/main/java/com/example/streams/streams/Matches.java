package com.example.streams.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Matches {

    public static void main(String[] args) {
        List<String>names= Arrays.asList("buvanesh","buvi","kumar");
        //anymatch
        boolean a=names.stream().anyMatch(name->name.startsWith("b"));
        System.out.println(a);

        //allMatch
        boolean b=names.stream().allMatch(name->name.startsWith("b"));
        System.out.println(b);

        //nonMathc non of the element start with b
        boolean c=names.stream().noneMatch(name->name.startsWith("b"));
        System.out.println(c);
    }
}
