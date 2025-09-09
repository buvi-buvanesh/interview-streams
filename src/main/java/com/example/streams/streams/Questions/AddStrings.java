package com.example.streams.streams.Questions;

public class AddStrings {

    public static void main(String[] args) {
        String s1="121",s2="11";
        int s1Length=s1.length()-1;
        int s2Length=s2.length()-1;
        int carry=0;
        StringBuffer stringBuffer=new StringBuffer();
        while (s1Length>=0||s2Length>=0||carry!=0){
            int s1Valid=s1Length>=0?s1.charAt(s1Length)-'0':0;
            int s2Valid=s2Length>=0?s2.charAt(s2Length)-'0':0;
            int sum=s1Valid+s2Valid+carry;
            carry=sum/10;
            stringBuffer.append(sum%10);
            s1Length--;
            s2Length--;
        }
        System.out.println(stringBuffer.reverse());
    }
}
