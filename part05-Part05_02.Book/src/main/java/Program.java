
public class Program {

    public static void main(String[] args) {
        // This is simply an empty main method where you are
        // free to experiment with your Book class.
        // An example that you can use for testing:
        String author = "J. K. Rowling";
        String title = "Harry Potter and the Sorcerer's Stone";
        int pageCount = 223;

       Book b = new Book(author, title, pageCount);
       System.out.println(b);

    }
}
