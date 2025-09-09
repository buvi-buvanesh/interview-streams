package com.example.streams.streams.Questions;

import java.util.Arrays;

public class ProductOfArray {
    public static void main(String[] args) {
        int []arry={1,2,3,4};
        //op->{24,12,8,6}
         int [] result=new int[arry.length];
        for (int i=0;i<arry.length;i++){
            int left=1;
            int right=1;
            //left
            for(int j=i-1;j>=0;j--){
                left*=arry[j];
            }
            for(int k=i+1;k<arry.length;k++){
                right*=arry[k];
            }
            result[i]=left*right;
            left=1;
            right=1;
        }
        Arrays.stream(result).forEach(System.out::println);
    }
}
