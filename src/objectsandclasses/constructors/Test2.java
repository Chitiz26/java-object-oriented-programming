package objectsandclasses.constructors;
//No arguement constructors
public class Test2
{
    Test2()
    {
        super();
        System.out.println("No arguement constructor invoked");
    }
    public static void main(String[] args)
    {
        Test2 t=new Test2();
    }
}
