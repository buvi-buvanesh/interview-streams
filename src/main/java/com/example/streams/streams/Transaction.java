package com.example.streams.streams;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

class TransactionPojo{
    private String date;
    private int amount;

    public TransactionPojo(String date, int amount) {
        this.date = date;
        this.amount = amount;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "TransactionPojo{" +
                "date='" + date + '\'' +
                ", amount=" + amount +
                '}';
    }
}

public class Transaction{
    public static void main(String[] args) {

        List<TransactionPojo>list=List.of(new TransactionPojo("22/10/3",2000),
                new TransactionPojo("22/10/3",1000),new TransactionPojo("22/10/3",900),
        new TransactionPojo("22/10/1",200),new TransactionPojo("22/10/4",300),
        new TransactionPojo("22/10/4",20));

        //grouping on speific date

        list.stream().collect(Collectors.groupingBy(ch->ch.getDate(),Collectors.summingInt(ch-> ch.getAmount()))).
                entrySet().forEach(System.out::println);

    }

}
