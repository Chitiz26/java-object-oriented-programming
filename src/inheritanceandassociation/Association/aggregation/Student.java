package inheritanceandassociation.Association.aggregation;

public class Student
{
    city city;
    Student(city city)
    {
        this.city=city;
    }
    void display()
    {
        System.out.println(city.name);
    }
}
