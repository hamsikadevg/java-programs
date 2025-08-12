public class ThreadDemo extends Thread
{
public void run()
{
 try{
	for(int i=1;i<=5;i++)
	{
		System.out.println(currentThread().getName() +" "  +i);
		Thread.sleep(500);
	}
}catch(Exception ex)
{}

}
public static void main(String args[]) throws Exception
{
ThreadDemo th1 = new ThreadDemo();
ThreadDemo th2 = new ThreadDemo();
ThreadDemo th3 = new ThreadDemo();

th1.setPriority(8);
th2.setPriority(2);
System.out.println(th1);
System.out.println(th1.isDaemon());
th1.start();
th2.start();
th2.join();
th3.start();


}
}