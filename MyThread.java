class BitsThread extends Thread
{
public void run()
{
	try
	{
	int i;
	for(i=1;i<=5;i++){
		System.out.println(Thread.currentThread().getName() +" :" +i);
		Thread.sleep(500);
	}

	}catch(Exception ex)
	{}
}
}
public class MyThread
{
public static void main(String args[])
{
BitsThread b = new BitsThread();
BitsThread b1 = new BitsThread();
b.setName("first");
b1.setName("second");
b.start();
b1.start();
}
}