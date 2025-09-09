package com.example.streams.streams.Questions;

public class RemoveDuplicatesSortedArrya2 {
 //it can allow not more than two duplicate
    public static void main(String[] args) {
        int[] a={1,1,2,2,2,3,4,4,4,5,6,6,6};
        int count=2;
        for (int i=2;i<a.length;i++){
            if(a[i]==a[i-2]){
                continue;
            }
            else {
                a[count++]=a[i];
            }
        }
        for (int n:a)
            System.out.println(n);

        System.out.println("unique reuslt"+count);
    }
}
