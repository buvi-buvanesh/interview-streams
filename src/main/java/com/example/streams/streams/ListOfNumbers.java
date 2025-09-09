package com.example.streams.streams;

import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;

public class ListOfNumbers {

    public static void main(String[] args) {
        List<Integer>list=List.of(1,2,3,4,5);

        //in simple

        IntSummaryStatistics intSummaryStatistics= list.stream().mapToInt(Integer::intValue).summaryStatistics();

        System.out.println(intSummaryStatistics.getMax()+" "+ intSummaryStatistics.getMin());

        //min

      int min=list.stream().sorted().findFirst().get();
        System.out.println("min"+min);

        //max

      int max=list.stream().sorted(Comparator.reverseOrder()).findFirst().get();
        System.out.println("max"+max);

        //sum of

        list.stream().mapToInt(Integer::intValue).sum();

      int sum=list.stream().reduce((a,b)->a+b).get();
        System.out.println("sum"+sum);

        //count
      int count= (int) list.stream().count();
        System.out.println("count"+count);

        //avg

        double avgi=list.stream().reduce(0,(a,b)->a+b);

        double avg=list.stream().reduce((a,b)->a+b).map(reuslt->reuslt/list.size()).get();
        System.out.println("avg"+avg);
    }
}
