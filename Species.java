public enum Species
{
    DOG ("Dog"), CAT("Cat");
    
    private final String NAME;
    private Species(String name)
    {
        NAME = name;
    }
    
    @Override
    public String toString()
    {
        return NAME;
    }
}