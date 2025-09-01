class A extends Thread{
    @Override

    public void run()
    {
       try {
        for (int i=0;i<15;i++)
        {
            System.out.println("abc");
            Thread.sleep(1000);
        }
       }
       catch (Exception e)
       {
        System.out.println("Something went Wrong");
       }
        
    }
}
     class Threads
    {
        public static void main(String []args) throws Exception
        {
            A myobj=new A();
            myobj.start();

            for(int j=0;j<15;j++)
            {
                System.out.println("123");
                Thread.sleep(1000);
            }
        }
    }
