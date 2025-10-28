public class Pet extends Record
{
    private int age;
    private Species species;
    private Status adoptionStatus;
    private Adopter adopter;
    
    public Pet(int id, int age, String name, Species species, Status adoptionStatus)
    {
        super(id, name);
        this.age = age;
        this.species = species;
        this.adoptionStatus = adoptionStatus;
    }
    
    public Pet(int id, int age, String name, Species species)
    {
        super(id, name);
        this.age = age;
        this.species = species;
    }
    
    public Pet(int id, int age, String name)
    {
        super(id, name);
        this.age = age;
        this.species = Species.DOG;     
        this.adoptionStatus = Status.AVAILABLE;
    }
    
    public boolean isAvailable()
    {
        return adoptionStatus == Status.AVAILABLE;
    }
    
    public void adopt()
    {
        System.out.println("The " + species + " " + name + " is being ADOPTED");
        adoptionStatus = Status.UNAVAILABLE;
    }
    
    public void setAdoptionStatus(Status adoptionStatus)
    {
        this.adoptionStatus = adoptionStatus;
    }
    
    public boolean isCat()
    {
        return species == Species.CAT;
    }
    
    public boolean isDog()
    {
        return species == Species.DOG;
    }
    
    public void setAge(int age)
    {
        this.age = age;
    }
    
    public void setAdopter(Adopter adopter)
    {
        this.adopter = adopter;
    }
    
    @Override
    public void makeSound() 
    {
        if (isCat()) 
        {
            System.out.println(getName() + " says meow!");
        } 
        else 
        {
            System.out.println(getName() + " says woof!");
        } 
    }
    
    @Override
    public String toString()
    {
        String str = super.toString() + " is a " + species + " of age " + age;
        if(isAvailable())
            str += " is available to adopt ";
        return str;
    }
}