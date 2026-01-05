public class Student {

}
public class Customer {

    
}
public class Test1 {
public static void main(String[] args)throws Exception
 {
Object O=Class.forName(args[0]).newInstance();
System.out.println("Object created for:"+o.getClass().getName());   
}
    
}