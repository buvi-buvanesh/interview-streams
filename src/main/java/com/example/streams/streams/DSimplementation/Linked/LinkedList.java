package com.example.streams.streams.DSimplementation.Linked;

public class LinkedList {

    private Node head;
    private Node tail;
    private int length;

    public LinkedList(int value){
        Node newNode=new Node(value);
        head=newNode;
        tail=newNode;
        length=1;
    }

    class Node{
       private int value;
       private Node next;

        public int getValue() {
            return value;
        }

        public void setValue(int value) {
            this.value = value;
        }

        public Node getNext() {
            return next;
        }

        public void setNext(Node next) {
            this.next = next;
        }

        public Node(int value){
           this.value=value;
       }
    }

    //traversing print
    public void print(){
        Node temp=head;
        while (temp.next!=null){
            System.out.println(temp.value);
            temp=temp.next;
        }
    }

    public void head(){
        System.out.println("head "+head.value);
    }

    public void tail(){
        System.out.println("tail "+tail.value);
    }

    public void length(){
        System.out.println("length " +length);
    }

    //append functionlity
    public void append(int value){
        Node newnode=new Node(value);
        if(length==0){
            head=newnode;
            tail=newnode;
        }else {
            tail.next=newnode;
            tail=newnode;
        }
        length++;
    }

    //remove last\
    public Node removeLast(){
        if (length==0)return null;
        Node temp=head;
        Node pre=head;
        while (temp.next!=null){
            pre=temp;
            temp=temp.next;
        }
        tail=pre;
        tail.next=null;
        length--;
        if (length==0){
            head=null;
            tail=null;
        }
        return temp;

    }

    //prepend
    public void prepend(int value){
        Node newNode=new Node(value);
        if(length==0){
            head=newNode;
            tail=newNode;
        }else {
            newNode.next=head;
            head=newNode;
        }
        length++;
    }

    //remove first element
    public Node removeFirst(){
        if (length==0)
            return null;
        Node temp=head;
        head=head.next;
        temp.next=null;
        length--;
        if (length==0)
            tail=null;
        return temp;
    }

    //get based on index
    public Node get(int index){
        if(index<0 || index>=length)
            return null;
        Node temp=head;
        for (int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp;
    }

    //setting the value at particular index
    public boolean setValue(int index,int value){
        Node temp=get(index);
        if (temp!=null){
            temp.value=value;
            return true;
        }
        return false;
    }

    public boolean insert(int index,int value){
        if (index<0 || index>length)
            return false;
        if (index==0){
            prepend(value);
            return true;
        }
        if (index==length){
            append(value);
            return true;
        }
        Node newNode=new Node(value);
        Node temp=get(index-1);
        newNode.next=temp.next;
        temp.next=newNode;
        length++;
        return true;
    }

    public Node remove(int index){
        if (index<0||index>=length)
            return null;
        if (index==0)
            removeFirst();
        Node prev=get(index-1);
        Node temp=prev.next;
        prev.next=temp.next;
        temp.next=null;
        length--;
        return temp;
    }

    public void reverse(){
        Node temp=head;
        head=tail;
        tail=temp;
        Node after=temp.next;
        Node before=null;
        for (int i=0;i<length;i++){
            after=temp.next;
            temp.next=before;
            before=temp;
            temp=after;
        }

    }

    public void swappingNumber(){
        Node temp=head;
        while(temp!=null&&temp.next!=null){
            int a= temp.value;
            int b=temp.next.value;
            int c=a;
            temp.value=b;
            temp.next.value=a;
            temp=temp.next.next;
        }
    }
    public void swapAdjacentValues() {
        Node temp = head;
        while (temp != null && temp.next != null) {
            // Swap the values of current and next node
            int tempVal = temp.value;
            temp.value = temp.next.value;
            temp.next.value = tempVal;

            // Move two steps forward
            temp = temp.next.next;
        }
    }
}
