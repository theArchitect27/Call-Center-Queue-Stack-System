public class CallCenterSystem {
    private QueueAsMyLinkedList<String> callQueue;
    private StackAsMyLinkedList<String> callResolved;

    public CallCenterSystem()
    {
        callQueue = new QueueAsMyLinkedList<>();
        callResolved = new StackAsMyLinkedList<>();
    }


    public void addCall(String call)
    {
        callQueue.enqueue(call);
    }


    public void answerNextCall()
    {
        if (callQueue.isEmpty())
        {
            System.out.println("No calls to be answered");
            return;
        }
        String call = callQueue.dequeue();
        callResolved.push(call);
    }


    public void undoLastCall()
    {
        if (callResolved.isEmpty())
        {
            System.out.println("No calls resolved  to undo");
            return;
        }
        String call = callResolved.pop();
        callQueue.enqueue(call);
    }


    public void displayStatus()
    {
        System.out.println("Call Queue: " + callQueue.toString());
        System.out.println("Resolved Stack: " + callResolved.toString());
    }


    public QueueAsMyLinkedList<String> getCallQueue()
    {
        return callQueue;
    }

    public StackAsMyLinkedList<String> getCallsResolved()
    {
        return callResolved;
    }
}
