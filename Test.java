import java.util.LinkedList;

public class Test
{
    private LinkedList<Pet> pets = new LinkedList<Pet>();
    private LinkedList<Adopter> adopters = new LinkedList<Adopter>();

    public Test()
    {
        adopters.add(new Adopter(1, "Perera", "0457861314", "German Shephered"));
        adopters.add(new Adopter(2, "Fernando", "0589165314", "Siamese"));
        adopters.add(new Adopter(3, "Rupasinghe", "0578216456", "Labrador"));
        pets.add(new Pet(1, 12, "Rocky", Species.DOG, Status.AVAILABLE));
        pets.add(new Pet(2, 6, "Kitty", Species.CAT, Status.PENDING));
        pets.add(new Pet(3, 16, "Sophie", Species.DOG, Status.UNAVAILABLE));
        adopt(1,2); 
    }

    public void petSpecies()
    {
        Pet pet = findPet(1); // Assuming you have petId defined somewhere

        if (pet.isCat()) 
        {
            System.out.println(pet.getName() + " is a cat!");
        } 
        else if (pet.isDog())
        {
            System.out.println(pet.getName() + " is a dog!");
        } 
        else
        {
            System.out.println(pet.getName() + " is not a cat or a dog.");
        }
    }

    public void adopt(int petId, int adopterId) 
{
        Pet pet = findPet(petId);
        Adopter adopter = findAdopter(adopterId);

        if (adopter == null || pet == null) 
        {
            handleInvalidAdoption(adopter, pet);
            return;
        }

        if (pet.isAvailable())
            handleSuccessfulAdoption(pet, adopter);
        else 
            handleUnavailablePet(petId);
    }

    private void handleInvalidAdoption(Adopter adopter, Pet pet) 
    {
        System.out.println("Adopter or pet not found. Please check the IDs and try again.");
    }

    private void handleSuccessfulAdoption(Pet pet, Adopter adopter) 
    {
        pet.adopt();
        pet.setAdoptionStatus(Status.UNAVAILABLE);
        pet.setAdopter(adopter);

        adopter.adopt(pet);

        if (pet.isAvailable()) 
            System.out.println("Pet adoption failed.");
        else
            System.out.println(adopter.getName() + " has adopted " + pet.getName() + ". Congratulations!");
    }

    private void handleUnavailablePet(int petId) 
    {
        System.out.println("Pet with ID " + petId + " is not available for adoption.");
    }

    private Pet findPet(int petId) 
    {
        for (Pet pet : pets) 
        {
            if (pet.getId() == petId) 
            {
                return pet;
            }
        }
        return null;
    }

    private Adopter findAdopter(int adopterId) 
    {
        for (Adopter adopter : adopters) 
        {
            if (adopter.getId() == adopterId) 
            {
                return adopter;
            }
        }
        return null;
    }
}