package com.example.streams.streams.Questions;

public class MaximumAvgofSubarray {

    public static void main(String[] args) {
        int []a={1,12,-5,-6,50,3};
        int k=4;
        int currentsum=0,maxSum=0;
        //sliding window approach

        if(a.length>=k){
            //first window
            for(int i=0;i<k;i++){
                currentsum+=a[i];
            }
            maxSum=currentsum;
            //remaining window
            for (int j=k;j<a.length;j++){
                currentsum=currentsum-a[j-k]+a[j];
                if(currentsum>maxSum)
                    maxSum=currentsum;
            }
            System.out.println("the avg is max sum "+(double)maxSum/4);
        }
    }
}
