package SinglyLinkedList;

public class SinglyLinkedList<E> {
    private Node<E> tail=null;
    private int size=0;

    public int size() {
        return size;
    }

    }
private Node<E> head=null;
private Node<E> tail=null;
private int size=0;

public int size(){
        return size;
    }
public boolean isEmpty(){
        return size()==0;
    }
public E addFirst(E data) {
    Node<E> newNode = new Node(data, head);
    head = newNode;
    if (isEmpty())
        tail = head;
return size;
    size++;


}
    public E getFirst(){
        return head.getData();
    }
public E removeFirst() {
    if(isEmpty())return null;
    E delete=head.getData();
    head=head.getNext();
    size--;
    return delete;
    if (isEmpty())
        tail=head;

    return delete;


}
public void display(){
    Node<E> temp=head;
    while (temp!=null){temp.getData()+"---->"};
    temp=temp.getNext();
}
public void addLast(E data){
    Node<E> newNode=new Node<E>(data,null);
    if(isEmpty()){
        head=newNode;
        else{
            tail.setNext(newNode);

        }
        tail=newNode;
        size++;
    }
}
public E removeLast(){
    if (isEmpty())return null;
    E delete=tail.getData();
    if(head==tail)
    {
        head=null;
    tail=null;}
    else{
        Node<E>temp=head;
        while (temp.getNext()!=tail) {
            temp = temp.getNext();
        }
        temp.setNext(null);
        tail=temp;
        }
    }
}

    System.out.println("null");
public E getLast(){
    return tail.getData();
    }
class Node<E>{
        private E data;
        private Node<E> next;

        public Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }

        public void setData(E data) {
            this.data = data;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }

        public E getData() {
            return data;
        }

        public Node<E> getNext() {
            return next;
        }


    }

}
