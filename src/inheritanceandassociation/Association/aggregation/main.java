package inheritanceandassociation.Association.aggregation;

public class main
{
    public static void main(String[] args)
    {
      city c=new city();
      Student s=new Student(c);
      s.display();
    }
}
