/*51.Create Book class for a library system.
• Instance variables: title, author, isbn.
• Static variable: totalBooks, a counter for the total number of book instances.
• Instance methods: borrowBook(), returnBook().
• Static method: getTotalBooks(), to get the total number of books in the library.*/

public class Book {
    static int totalNumOfBooks;
    String title;
    String author;
    String isbn;
    boolean isBorrowed;

    static{
        totalNumOfBooks = 0;
    }
    {   //object initialization
        totalNumOfBooks++;
    }

    Book(String isbn, String title, String author){
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }
    Book(String isbn){
        this.isbn = isbn;
        this.title = "Unknown";
        this.author = "Unknown";
    }

    static int getTotalNumOfBooks(){
        return totalNumOfBooks;
    }

    void borrowBook(){
        if(isBorrowed){
            System.out.println("This book " + this.title+ " is already borrowed");
        }else {
            this.isBorrowed = true;
            System.out.println("Successfully Borrowed " + this.title);
            Book.totalNumOfBooks--;

        }
    }

    void returnBook(){
        if(isBorrowed){
            System.out.println(this.title + " Returned Successfully");
            this.isBorrowed = false;
            Book.totalNumOfBooks++;
        }else{
            System.out.println("The book " +this.title + " is still in the Library");
        }
    }

    static void main(String[] args) {
        Book atomicHabits = new Book("ah223", "Atomic Habits", "James Clear");
        Book deepWork = new Book("dw456");

        System.out.println("atomicHabits: ");
        System.out.println(atomicHabits.author);
        System.out.println(atomicHabits.title);
        System.out.println(atomicHabits.isbn);

        System.out.println("deepWork: ");
        System.out.println(deepWork.author);
        System.out.println(deepWork.title);
        System.out.println(deepWork.isbn);

        System.out.println(Book.getTotalNumOfBooks());

        atomicHabits.borrowBook();
        System.out.println(Book.getTotalNumOfBooks());
        atomicHabits.borrowBook();
        atomicHabits.returnBook();
        atomicHabits.borrowBook();
        atomicHabits.borrowBook();
        System.out.println(Book.getTotalNumOfBooks());

        deepWork.borrowBook();
        deepWork.borrowBook();
        deepWork.returnBook();
        deepWork.borrowBook();
        deepWork.returnBook();
        System.out.println(Book.getTotalNumOfBooks());
    }
}
