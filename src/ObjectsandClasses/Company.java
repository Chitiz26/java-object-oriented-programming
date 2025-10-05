package ObjectsandClasses;
//Initialization of objects by using method
public class Company
{
    String name;
    int id;
    void set(String s , int b)
    {
        this.name=s;
        this.id=b;
    }
    void display()
    {
        System.out.println("Name: "+name);
        System.out.println("Employee id: "+id);
    }

    public static void main(String[] args)
    {
        Company employee1=new Company();
        employee1.set("Alex",345728);
        employee1.display();
    }
}
