public class PrintThreads
{
public static void printAllRunningThreads() {
    // Get the root thread group
    ThreadGroup rootGroup = Thread.currentThread().getThreadGroup();
    while (rootGroup.getParent() != null) {
        System.out.println("root: " + rootGroup);	
        rootGroup = rootGroup.getParent();
       System.out.println("parent of main: " + rootGroup);	
    }

    // Estimate the number of active threads
    int estimatedSize = rootGroup.activeCount() * 2;
    Thread[] threads = new Thread[estimatedSize];
    int actualSize = rootGroup.enumerate(threads, true);

    System.out.println("List of all active threads:");
    for (int i = 0; i < actualSize; i++) {
        Thread t = threads[i];
        System.out.println("Thread name: " + t.getName() + ", State: " + t.getState());
    }
}
public static void main(String args[])
{
ThreadGroup rootGroup = Thread.currentThread().getThreadGroup();
//System.out.println(rootGroup);
printAllRunningThreads();
}
}