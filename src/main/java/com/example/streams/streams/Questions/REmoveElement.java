package com.example.streams.streams.Questions;

public class REmoveElement {
    public static void main(String[] args) {
        int remove[]={2,2,3,4,5,2,1};
        int target=2;
        int count=0;

        for (int r = 0; r < remove.length; r++) {
            if(target!=remove[r])
                remove[count++]=remove[r];
        }

        System.out.println(count);
    }

}
