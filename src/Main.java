public class Main
{

    public static void main(String[] args)
    {
        CallCenterSystem system = new CallCenterSystem();

        // Add calls
        system.addCall("Call 1");
        system.addCall("Call 5");
        system.addCall("Call 3");


        System.out.println("Initial Status");
        system.displayStatus();


        system.answerNextCall();
        system.answerNextCall();
        System.out.println("\n After Answering 2 Calls");
        system.displayStatus();


        system.undoLastCall();
        System.out.println("\n After Undoing Last Call ");
        system.displayStatus();


        system.answerNextCall();
        system.answerNextCall();
        System.out.println("\n After Answering Remaining Calls ");
        system.displayStatus();


        system.undoLastCall();
        system.undoLastCall();
        System.out.println("\n  After Undoing All Resolved Calls ");
        system.displayStatus();
    }
}