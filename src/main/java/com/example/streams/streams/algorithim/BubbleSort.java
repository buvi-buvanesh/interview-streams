package com.example.streams.streams.algorithim;

import java.util.Arrays;

public class BubbleSort {

    public static void main(String[] args) {
        int a[]={3,2,4,1,6};

//        for(int i=a.length-1;i>=0;i--){
//            for (int j=0;j<=i-1;j++){
//                if(a[j]>a[j+1]){
//                    int temp=a[j+1];
//                    a[j+1]=a[j];
//                    a[j]=temp;
//                }
//            }
//        }


        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length-1;j++){
                if(a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        System.out.println();

        Arrays.stream(a).forEach(i->System.out.println(i));
    }
}
