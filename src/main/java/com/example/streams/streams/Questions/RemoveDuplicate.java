package com.example.streams.streams.Questions;

public class RemoveDuplicate {

    public static void main(String[] args) {
        int reu[]={1,1,2,3,3,4,4,5};
        int count=0;
        for (int i = 0; i < reu.length-1; i++) {
            if(reu[i]==reu[i+1])
                continue;
            else
                reu[count++]=reu[i];
        }
        reu[count++] = reu[reu.length - 1];
        for (int coun=count;coun<reu.length;coun++){
            reu[coun]=0;
        }
        for (int n:reu)
            System.out.println(n);

        System.out.println("non duplicated count  "+count);

    }
}
