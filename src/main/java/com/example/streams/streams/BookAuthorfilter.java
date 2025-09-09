package com.example.streams.streams;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class BookAuthorfilter {

    public static void main(String[] args) {
        List<Book> books= Arrays.asList(new Book(1,"pirate",new Author(01,"buvanesh",25)),
                new Book(3,"party",new Author(03,"kumar",52))
        ,new Book(2,"lol",new Author(02,"buvi",28)));


        List<String>filteredAuthors=new ArrayList<>();

        Map<String,Author> fetchingauthorsfrombook=new HashMap<>();

        //fitler by authors age
        filteredAuthors=books.stream().map(Book::getAuthor).
                filter(age->age.getAuthorAge()>30).
                map(Author::getAuthorName).
                map(String::toUpperCase).
                toList();

        System.out.println(filteredAuthors);


        fetchingauthorsfrombook=books.stream().collect(Collectors.toMap(Book::getBookName,Book::getAuthor));

        System.out.println(fetchingauthorsfrombook);


        //author Age sum

       Integer agee= books.stream().map(Book::getAuthor).collect(Collectors.summingInt(Author::getAuthorAge));

        Long age=books.stream().
                map(Book::getAuthor).
                filter(ages->ages.getAuthorAge()>50).
                map(Author::getAuthorAge).
                reduce(0,(sum,i)->sum+i).longValue();

        List<Integer> intger=List.of(1,2,2,3,4,5);
        System.out.println(intger.stream().reduce(0,(sum,i)->sum+i).intValue()+"iam insidide");

        System.out.println(age+" ->age");


        //author name longer than 4 character

        List<String>authorName=new ArrayList<>();

        authorName=books.stream().
                map(Book::getAuthor).
                filter(author -> author.getAuthorName().length()>4).
                map(Author::getAuthorName).toList();
        System.out.println("char greater than 4-> "+authorName);
    }
}
