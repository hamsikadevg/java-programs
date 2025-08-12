class MyRunnalbe implements Runnable
{
public synchronized  void run()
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
public class SynDemo
{
public static void main(String args[])
{
MyRunnalbe r = new MyRunnalbe();
Thread th = new Thread(r);
th.start();

Thread th1 = new Thread(r);
th1.start();


}
}