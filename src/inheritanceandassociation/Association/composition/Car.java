package inheritanceandassociation.Association.composition;

public class Car
{
    Engine engine=new Engine();
    void drive()
    {
        engine.Start();
    }
}
