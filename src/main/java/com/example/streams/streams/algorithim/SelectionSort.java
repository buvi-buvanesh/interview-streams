package com.example.streams.streams.algorithim;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SelectionSort {

    public static void main(String[] args) {
        int a []={2,3,4,3,6,1,5};

        for(int i=0;i<a.length;i++){
            for(int j=i;j<a.length;j++){
               if(a[i]<a[j]){
                   int temp=a[j];
                   a[j]=a[i];
                   a[i]=temp;
               }
            }
        }
        Arrays.stream(a).forEach(System.out::println);
    }
}
