package stack;

public class Stack {
    public interface stack<E> {
    public boolean isEmpty();
    public int size();
    public void push (E data);
    public E pop();
    public E top();

}
}
