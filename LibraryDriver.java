//Oleksandra Chebotar
// C00325201
//26.11.2026
//Lab 9
public class LibraryDriver
{
    public static void main(String[] args)
    {
        LibraryItem[] items = {
            new Book("B001", "George Orwell", "Animal Farm", 112),
            new CD("C001", "The Beatles", "Abbey Road", 17)
        };

        for (LibraryItem item : items)
        {
            LoanItem loanItem = (LoanItem) item;
            System.out.printf("%s%nLoan price: $%.2f%n%n",
                    item, loanItem.calculatePrice());
        }
    }
}
