package com.example.streams.streams.Questions;

import java.util.Stack;

public class stackOne {

    public static void main(String[] args) {
        System.out.println(result("{][]"));
    }

    public static String result (String input){
        if(input.length()%2!=0)
            return "not valid";
        Stack<Character>stack=new Stack<>();
        for (char ch:input.toCharArray()){
            if(ch=='['||ch=='{'||ch=='('){
                stack.push(ch);
            }
            else {
                if(stack.pop()!=ch){
                    return "not vaild";
                }

            }
        }

        return "valid";
    }
}
