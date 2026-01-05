public class test3 {

    public static void main(String [] args)throws Exception{
        Thread t=new Thread();
        System.out.println(t instanceof Runnable);
        System.out.println(t instanceof Object);

    }
}