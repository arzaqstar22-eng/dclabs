package singly_linledlist;

public class singlylinkedlist<E> {


    class Node<E>{
        private E data;
        private Node<E> next;

        public Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;}}

    private Node<E> head= null;
    private Node<E> tial=null;
    private int size=0;

    public int size(){
        return size;}

    public boolean isempty(){
        return size()==0;}

    public void addfirst(E data){
        Node<E> newNode=new Node(data , head);
        head= newNode;
        Node<E> tail;
        if( isempty())
            tail=head;
        size++;}
    public E getfirst(){
        return head.getData();
    }


    public E removefirst(){
        if (isempty())return null;
        E delete= head.getData();
        head=head.getNext();
        size--;
        Node<E> tail;
        if(isempty())
            tail=head;
        return delete;

    }
    public void display(){
        Node<E> temp=head;
        while (temp!=null){
            System.out.print(temp.getData()+"-->");
            temp=temp.getNext();
        }
        System.out.print("null");
        
    }
    public void addlast(E data){
        Node<E> newNode= new Node(data ,null);
        if (isempty())
            head=newNode;
        else
            tial.setNext(newNode);
      tial=newNode;
      size++;
    }
    public E getlist(){
        return tial.getData();
    }

}



