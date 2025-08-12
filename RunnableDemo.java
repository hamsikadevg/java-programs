class MyThread implements Runnable
{
public void run()
{
 try
{
	for(int i=1;i<=5;i++)
	{
		System.out.println(Thread.currentThread().getName() + ":" +i);
		Thread.sleep(500);
	}
}catch(Exception ex)
{
System.out.println(ex);
}
}
}
public class RunnableDemo
{
public static void main(String args[])
{
MyThread m = new MyThread();
Thread th = new Thread(m);
th.setName("first");
th.start();
}
}