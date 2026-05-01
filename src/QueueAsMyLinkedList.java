public class QueueAsMyLinkedList<E> {
    private MyLinkedList<E> callQueue;

    public QueueAsMyLinkedList() {
        callQueue = new MyLinkedList<E>();
    }

    public void enqueue(E newElement)
    {
        callQueue.append(newElement);
    }

    public E dequeue()
    {
        E temp = null;
        boolean isDone = false;

        temp = callQueue.getFirst();
        if (temp != null)
        {
            isDone = callQueue.delete(temp);
        }
        if (isDone)
            return temp;
        else
            return null;
    }

    public int size()
    {
        return callQueue.size();
    }

    public boolean isEmpty()
    {
        return callQueue.isEmpty();
    }

    public String toString()
    {
        return callQueue.toString();
    }
}
