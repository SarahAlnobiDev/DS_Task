package t_practical.CircularyLinkedList;

public class main {
    public static void main(String[] args) {
       CircularyLinkedList<Integer> clist=new CircularyLinkedList<Integer>();
        clist.addFirst(1);
        clist.addFirst(3);
        clist.addFirst(5);
        clist.addFirst(7);
        clist.addLast(9);
        clist.removeFirst();
        clist.display();
        System.out.println(clist.getFirst());
        System.out.println(clist.getLast());
    }

}
