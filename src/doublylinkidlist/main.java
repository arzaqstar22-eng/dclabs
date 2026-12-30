package doublylinkidlist;

public class main {
    public static void main(String[] args) {

        doublylinkidlist<Integer> list = new  doublylinkidlist<>();

        // Add elements
        list.addFirst(10);
        list.addLast(20);
        list.addLast(30);
        list.addLast(40);

        // Remove first
        list.removeFirst();

        // Remove last
        list.removeLast();


    }
}
