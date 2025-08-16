class a implements Runnable{
    public void run()
    {
       for(int i=1;i<=10;i++)
    {
    System.out.println("jump in");
           try {
               Thread.sleep(10);
           } catch (InterruptedException ex) {
           }
}
    }
}

class b implements Runnable
{
    public void run()
    {
      for(int i=1;i<=10;i++)
    {
    System.out.println("jump out");
          try {
              Thread.sleep(10);
          } catch (InterruptedException ex) {
          }
}
    }
}

public class laptop {  
    public static void main(String[] args)  {
         Runnable obj1 = new a();
         Runnable obj2 = new b();
         Thread t1 = new Thread(obj1);
         Thread t2 = new Thread(obj2);
        t1.start();
        t2.start();
        }
    }
