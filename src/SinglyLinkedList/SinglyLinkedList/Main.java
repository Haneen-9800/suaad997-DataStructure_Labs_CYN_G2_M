package SinglyLinkedList.SinglyLinkedList;

import SinglyLinkedList.SinglyLinkedList;

public class Main {
    public static void main(String[] args){
        SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
        slist.addFirst("Han");
        slist.addFirst("LK");
        slist.addFirst("Haneen");
        slist.addFirst("Taesan");
        System.out.println(slist.getFirst());
        System.out.println(slist.getFirst());
        slist.removeFirst();
        slist.display();
    }
}
