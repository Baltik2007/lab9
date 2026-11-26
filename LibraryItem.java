//Oleksandra Chebotar
// C00325201
//26.11.2026
//Lab 9
public abstract class LibraryItem
{
    private String type;
    private String ID;

    public LibraryItem(String type, String ID)
    {
        this.type = type;
        this.ID = ID;
    }

    public String getType()
    {
        return type;
    }

    public String getID()
    {
        return ID;
    }
}
