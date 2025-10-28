public class AdoptionCenter
{
    private final char YES = 'Y';
    private Pets pets = new Pets();
    private Adopters adopters = new Adopters();

    public AdoptionCenter()
    {
        menu();
    }

    private void menu()
    {
        char action = readAction();
        switch (action)
        {
            case 'A': addPet(); break;
            case 'B': addAdopter(); break;
            case 'C': editPetInfo(); break;
            case 'D': editAdopterInfo(); break;
            case 'E': adopt(); break;
            case 'F': displayPets(); break;
            case 'G': displayAdopters(); break;
            case 'H': generateReports(); break;
            case 'I': goodbye(); break;
            case 'X': exit(); break;
            case '?': help(); break;
            default: error();
        }
    }

    private char readAction()
    {
        System.out.println("Please enter your choice (A, B, C, D, E, F, G, H, I, X, ?): ");
        return In.nextUpperChar();
    }

    private void addPet()
    {
        pets.add();
        menu();
    }

    private void addAdopter()
    {
        adopters.add();
        menu();
    }

    private void editPetInfo()
    {
        pets.edit();
        menu();
    }

    private void editAdopterInfo()
    {
        adopters.edit();
        menu();
    }

    public void adopt() 
    {
        int adopterId = In.readInt("Enter the ID of the adopter: ");
        Adopter adopter = adopters.find(adopterId);

        int petId = In.readInt("Enter the ID of the pet to adopt: ");
        Pet pet = pets.find(petId);

        if (adopter != null && pet != null) 
        {
            if (pet.isAvailable()) 
            {
                pet.adopt();
                pet.setAdoptionStatus(Status.UNAVAILABLE);
                pet.setAdopter(adopter);

                adopter.adopt(pet);

                System.out.println(adopter.getName() + " has adopted " + pet.getName() + ". Congratulations!");
            } 
            else 
            {
                System.out.println("Pet with ID " + petId + " is not available for adoption.");
            }
        } 
        else 
        {
            System.out.println("Adopter or pet not found. Please check the IDs and try again.");
        }

        menu();
    }

    private void displayPets()
    {
        System.out.println("Pets: ");
        System.out.println(pets);
        menu();
    }

    private void displayAdopters()
    {
        System.out.println("Adopters: ");
        System.out.println(adopters);
        menu();
    }

    private void generateReports()
    {
        System.out.println("Generating reports...");
        adopters.show();
        pets.show();
        menu();
    }

    private void goodbye()
    {
        System.out.println("Goodbye!!! Have a nice day");
        menu();
    }

    private void exit()
    {
        if (!confirm())
            menu();
    }

    private boolean confirm()
    {
        System.out.println("Are you sure (y/n)?: ");
        return In.nextUpperChar() == YES;
    }

    private void help()
    {
        System.out.println("Welcome to the Help section of Paw House. Enter:");
        System.out.println("A to Add a Pet");
        System.out.println("B to Add an Adopter");
        System.out.println("C to Edit Pet Information");
        System.out.println("D to Edit Adopter Information");
        System.out.println("E to Adopt");
        System.out.println("F to Display Pet Information");
        System.out.println("G to Display Adopter Information");
        System.out.println("H to Generate Reports");
        System.out.println("I for goodbye");
        System.out.println("X to exit");
        menu();
    }

    private void error()
    {
        System.out.println("Error! No action found. Please try again later");
        menu();
    }
}