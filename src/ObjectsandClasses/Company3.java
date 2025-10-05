package ObjectsandClasses;
//Initialization of objects by using constructors
public class Company3
{
    String name;
    int id;
    Company3(String name,int id)
    {
        this.id=id;
        this.name=name;
    }
     void display()
     {
         System.out.println("Name: "+name);
         System.out.println("id: "+id);
     }
    public static void main(String[] args)
    {
       Company3 employee1=new Company3("Alex",67435);
       employee1.display();
    }
}
