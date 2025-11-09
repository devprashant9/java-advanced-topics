package classesAndObjects.topLevelClass;

public class StaticKeyword {
    public static void main(String[] args) {

        System.out.println(Book.sales); // 0

        Book book1 = new Book(5);
        System.out.println(book1.sellBooks(5));
        System.out.println(Book.sales); // 5
        System.out.println("Accessed By Non Static Members: " +book1.sales); // not recommended but allowed

        // System.out.println(Book.books); // JVM confused which one to give

        Book book2 = new Book(3);
        System.out.println(book1.sellBooks(2));
        System.out.println(Book.sales); // 7
    }
}

class Book {
    static int sales = 0;
    int books;

    public Book(int books) {
        this.books = books;
    }

    public int sellBooks(int numberOfBooksSold) {
        return sales += numberOfBooksSold;
    }
}

// Static Keyword
// Same Variable Shared With All Instances
// Can Be Accessed By Non-Static Members And Methods As Loaded When Class Loads
// Can Be Accessed By Static Members And Methods
// Static Members And Methods Can Not Access Non-Static Members And Methods
// Static Method DOnt Require Object For Invocation