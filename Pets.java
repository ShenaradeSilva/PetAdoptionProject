import java.util.LinkedList;

public class Pets extends Records
{
    @Override
    public Pet find(int id)
    {
        return (Pet)super.find(id);
    }

    public LinkedList<Pet> find(String name) 
    {
        LinkedList<Pet> pets = new LinkedList<>();

        for (Pet pet : pets) 
        {
            if (pet.getName().equals(name))
                pets.add(pet);
        }
        return pets;
    }
    
    public void add()
    {
        System.out.println("Add a Pet: ");
        Pet pet = new Pet(++id, In.readInt("Age (in months) "), In.readString("Name "),
                            In.readSpecies("Preffered Species "));
        super.add(pet);   
        System.out.println(pet.toString() + " is being added");
    }
    
    public void edit() 
    {
        System.out.println("Edit Pet");
        int idToEdit = In.readInt("the ID of the pet to edit ");

        Pet pet = find(id);

        if (pet != null) 
        {
            System.out.println("Pet found:\n" + pet.toString());

            pet.setName(In.readName("Enter new name "));
            pet.setAge(In.readInt("Enter new age "));
            System.out.println("Pet details updated:\n" + pet.toString());
        } 
        else
            System.out.println("Pet with ID " + id + " not found!");
    }

    @Override
    public String toString()
    {
        return "Pets " + super.toString();
    }
}