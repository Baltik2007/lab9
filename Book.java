//Oleksandra Chebotar
// C00325201
//26.11.2026
//Lab 9
public class Book extends LibraryItem implements LoanItem
{
    private String author;
    private String title;
    private int numPages;

    public Book(String ID, String author, String title, int numPages)
    {
        super("Book", ID);
        this.author = author;
        this.title = title;
        this.numPages = numPages;
    }

    @Override
    public double calculatePrice()
    {
        return 0.50 + numPages * 0.01;
    }

    @Override
    public String toString()
    {
        return getType() + " [ID=" + getID() + ", title=" + title
                + ", author=" + author + ", pages=" + numPages + "]";
    }
}
