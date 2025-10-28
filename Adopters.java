import java.util.LinkedList;

public class Adopters extends Records
{
    public Adopter find(int id)
    {
        return (Adopter)super.find(id);
    }

    public LinkedList<Adopter> find(String name) 
    {
        // to do
        // adopter will say the pets they want and the system will provide the details of those pets
        LinkedList<Adopter> adopters = new LinkedList<>();

        for (Adopter adopter : adopters) 
        {
            if (adopter.getName().equals(name))
                adopters.add(adopter);
        }
        return adopters;
    }

    public void add()
    {
        System.out.println("Add a Adopter");
        // int id, String name, String contactNumber, String adoptionPreferences, String match, Adopter adopter
        Adopter adopter = new Adopter(++id, In.readName("name"),
                In.readString("contact number"),
                In.readName("preference"));
        super.add(adopter);
        System.out.println(adopter.toString() + " is being successfully added!");
    }

    public void edit() 
    {
        System.out.println("Edit an adopter");
        int idToEdit = In.readInt("Enter the ID of the adopter to edit ");

        Adopter adopter = find(idToEdit);

        if (adopter != null) 
        {
            displayAdopterDetails(adopter);
            editAdopterDetails(adopter);
            displayUpdatedDetails(adopter);
        } 
        else
            System.out.println("Adopter with ID " + idToEdit + " not found!");
    }

    private void displayAdopterDetails(Adopter adopter) 
    {
        System.out.println("Adopter found:\n" + adopter.toString());
    }

    private void editAdopterDetails(Adopter adopter) 
    {
        adopter.setName(In.readName("Enter new name "));
        adopter.setContactNumber(In.readString("Enter new contact number "));
        adopter.setAdoptionPreferences(In.readName("Enter new adoption preferences "));
    }

    private void displayUpdatedDetails(Adopter adopter) 
    {
        System.out.println("Adopter details updated:\n" + adopter.toString());
    }

    @Override
    public String toString()
    {
        return "Adopters\n " + super.toString();
    }
}