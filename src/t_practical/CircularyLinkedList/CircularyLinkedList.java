package t_practical.CircularyLinkedList;

public class CircularyLinkedList <E>{
    private Node<E> tail;
    private int size;

    public CircularyLinkedList(){
        tail=null;
        size=0;
    }
    public int size(){return size;}

    public boolean isEmpty(){
        return size()==0;
    }

    public E getFirst(){
        if(isEmpty()) return null;
        return tail.getNext().getdata();
    }

    public E getLast(){
        if(isEmpty()) return null;
        return tail.getdata();
    }

    public void addFirst(E data){
        if(isEmpty()){
            Node<E> newNode=new Node(data,null);
            tail=newNode;
            newNode.setNext(tail);
        }
        else {
            Node<E> newNode=new Node(data,tail.getNext());
            tail.setNext(newNode);
        }
        size++;
    }

    public void addLast(E data){
        addFirst(data);
        tail=tail.getNext();
    }

    public E removeFirst(){
        if(isEmpty()) return null;
        E delet= tail.getNext().getdata();
        if(tail==tail.getNext())
            tail=null;
        else
            tail.setNext(tail.getNext().getNext());
        size--;
        return delet;
    }

    public E removeLast(){
        if(isEmpty()) return null;
        E delet= tail.getdata();
        if(tail==tail.getNext())
            tail=null;
        else {
            Node<E> temp=tail.getNext();
            while (temp.getNext()!=tail){
                temp=temp.getNext();
            }
            temp.setNext(tail.getNext());
            tail=temp;
        }
        size--;
        return delet;
    }

    public void display(){
        if(isEmpty())return;
        Node<E> temp=tail.getNext();
        do{
            System.out.println(temp.getdata()+"-->");
            temp=temp.getNext();
        }while (temp!=tail.getNext());
        System.out.println("go first: "+ temp.getdata());
    }

    public void rorate(){
        if(isEmpty())return;
        tail=tail.getNext();
    }

      class Node<E>{
        private E data;
        private Node <E> next;

        public Node(E e, Node<E> n){
            data =e;
            next = n;
        }

        public E getdata() {
            return data;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> n) {
            next=n;
        }

        public void setData(E data) {
            this.data = data;
        }
    }
}
