//Oleksandra Chebotar
// C00325201
//26.11.2026
//Lab 9
public class CD extends LibraryItem implements LoanItem
{
    private String band;
    private String title;
    private int numTracks;

    public CD(String ID, String band, String title, int numTracks)
    {
        super("CD", ID);
        this.band = band;
        this.title = title;
        this.numTracks = numTracks;
    }

    @Override
    public double calculatePrice()
    {
        return 0.75 + numTracks * 0.10;
    }

    @Override
    public String toString()
    {
        return getType() + " [ID=" + getID() + ", title=" + title
                + ", band=" + band + ", tracks=" + numTracks + "]";
    }
}
