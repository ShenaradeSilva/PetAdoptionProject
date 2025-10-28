public class Adopter extends Record
{
    private String contactNumber;
    private String adoptionPreferences;
    
    public Adopter(int id, String name, String contactNumber, String adoptionPreferences)
    {
        super(id, name);
        this.contactNumber = contactNumber;
        this.adoptionPreferences = adoptionPreferences;
    }
    
    public String getPreferences()
    {
        return adoptionPreferences;
    }
    
    public void setContactNumber(String contactNumber)
    {
        this.contactNumber = contactNumber;
    }
    
    public void setAdoptionPreferences(String adoptionPreferences)
    {
        this.adoptionPreferences = adoptionPreferences;
    }
    
    public void adopt(Pet pet) 
    {
        System.out.println("Adopter " + getName() + " is adopting a pet: " + pet.getName());
        
        System.out.println("Updating adopter information after adoption...");
        System.out.println("Previous adoption preferences: " + adoptionPreferences);
        System.out.println("Previous contact number: " + contactNumber);

        // Assume the adopter may update preferences and contact number after adoption
        setAdoptionPreferences("New preferences after adoption");
        setContactNumber("New contact number after adoption");

        System.out.println("Updated adoption preferences: " + adoptionPreferences);
        System.out.println("Updated contact number: " + contactNumber);
    }
    
    @Override
    public void makeSound() 
    {
        System.out.println(getName() + " is excited about adopting a pet!");
    }
    
    @Override 
    public String toString()
    {
        return super.toString() + " is an adopter and prefers adopting " + adoptionPreferences + ". The contact number is " + contactNumber;
    }
}