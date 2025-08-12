public class Demo extends Thread
{
public void run()
{
try{
for(int i=1;i<=10;i++){
System.out.println(currentThread().getName() + i);
Thread.sleep(500);
}
}catch(Exception ex)
{}
}
public static void main(String args[]) throws Exception
{
Demo d1 = new Demo();
Demo d2 = new Demo();

d1.setName("one");
d2.setName("two");

d1.start();
d2.start();
d1.join();



}
}