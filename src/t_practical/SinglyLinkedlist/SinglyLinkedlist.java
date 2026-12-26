package t_practical.SinglyLinkedlist;

import t_theory.linkedlist.MylinkedList;

public class SinglyLinkedlist <E>{
     private Node<E> head=null;
     private Node<E> tail=null;
     private int size=0;

     public int size(){return size;}

     public boolean isEmpty(){return size()==0;}

     public void addFirest(E data) {
         Node<E> newNode = new Node(data, head);
         if (isEmpty())
             tail = head;

         size++;
     }

     public E getFirest(){
             return head.getElement();}


     public E removeFirest(){
      if(isEmpty()) return null;

      E delete=head.getElement();
      head=head.getNext();
      size--;

      if(isEmpty()) tail=head;
      return delete;
     }

     public void addLast(E data){
         Node <E> newNode=new Node(data,null);
         if(isEmpty()) head=newNode;
         else
             tail.setNext(newNode);
         tail=newNode;
         size++;
     }

     public E getLast(){
         return tail.getElement();
     }

     public E removeLast(){
         if(isEmpty()) return null;
         E delet= tail.getElement();
         if(head==tail){
             head=null;
             tail=head;
         }
         else {
           Node<E> temp=head;
           while (temp.getNext() !=tail){
              temp=temp.getNext();
           }
           temp.setNext(null);
           tail=temp;
         }
         size--;
         return delet;
     }

     public void display(){
         Node<E> temp=head;
         while (temp !=null){
             System.out.println(temp.getElement()+"--->");
             temp=temp.getNext();
         }
         System.out.println("null");
     }

      class Node<E>{
        private E element;
        private Node<E> next;

        public Node(E e, Node<E> n){
            element =e;
            next = n;
        }

        public E getElement() {
            return element;
        }

          public void setElement(E element) {
              this.element = element;
          }

          public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> n) {
            next=n;
        }


    }
}
