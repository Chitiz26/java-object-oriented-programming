package ObjectsandClasses;
//Initialization of objects by using reference variable
public class Company2
{
 String name;
 int id;
    public static void main(String[] args)
    {
        Company2 employee=new Company2();
        employee.name="Alex";
        employee.id=763849;
        System.out.println(employee.name+" "+employee.id);
    }
}
