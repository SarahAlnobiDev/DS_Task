package t_practical.SinglyLinkedlist;

public class main {
    public static void main(String[] args) {
        SinglyLinkedlist<String > slist=new SinglyLinkedlist<String>();

        slist.addFirest("sara");
        slist.addFirest("Mohammed");
        //slist.removeFirest();
       // slist.addLast("Alnobi");
        slist.addFirest("XZero");
        slist.removeLast();
        slist.display();
    }
}
