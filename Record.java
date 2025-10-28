public abstract class Record
{
    protected int id;
    protected String name;
    
    public Record(int id, String name)
    {
        this.id = id;
        this.name = name;
    }
    
    public int getId()
    {
        return id;
    }
    
    public String getName()
    {
        return name;
    }
    
    public boolean matches(int id)
    {
        return this.id == id;
    }

    public void show()
    {  
        System.out.println(toString());   
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public abstract void makeSound();
    
    @Override
    public String toString()
    {
        return "The id of " + id + " and name " + name;
    }
}