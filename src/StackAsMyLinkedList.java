public class StackAsMyLinkedList<E>
{
    private MyLinkedList<E> callStack;

    public StackAsMyLinkedList()
    {
        callStack = new MyLinkedList<E>();
    }


    public void push(E newElement)
    {
        callStack.prepend(newElement);
    }


    public E pop()
    {
        E temp = null;
        boolean isDone = false;

        temp = callStack.getFirst();
        if (temp != null)
        {
            isDone = callStack.delete(temp);
        }
        if (isDone)
            return temp;
        else
            return null;
    }


    public int size()
    {
        return callStack.size();
    }


    public boolean isEmpty()
    {
        return callStack.isEmpty();
    }


    public String toString()
    {
        return callStack.toString();
    }
}