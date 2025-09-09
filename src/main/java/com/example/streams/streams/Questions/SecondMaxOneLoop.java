package com.example.streams.streams.Questions;

public class SecondMaxOneLoop {

    public static void main(String[] args) {
        int []a={1,23,9,8,6,99};
        int result;
        if(a.length>2){
            result=resultValid(a);
        }
        else
            result= a[0]>a[1]?a[1]:a[0];

        System.out.println(result);

    }

    public static int resultValid(int []m){
        int max1;
        int max2;
        if(m[0]>m[1]){
            max1=m[0];
            max2=m[1];
        }
        else {
            max1=m[1];
            max2=m[2];
        }
        for(int i=2;i<m.length;i++){
           if(m[i]>max1){
               max2=max1;
               max1=m[i];
           } else if (m[i]>max2) {
               max2=m[i];
           }
        }
        return max2;
    }
}
