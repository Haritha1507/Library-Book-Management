import java.util.*;

class Book {
    int id;
    String title;
    String author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public String toString() {
        return title + " by " + author + " (ID: " + id + ")";
    }
}

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

public class LibraryManagement {

    static Stack<Book> returnStack = new Stack<>();
    static Queue<Student> issueQueue = new LinkedList<>();

    public static void returnBook(Book book) {
        returnStack.push(book);
        System.out.println("Returned: " + book);
    }

    public static void requestBook(Student student) {
        issueQueue.offer(student);
        System.out.println(student + " added to the issue queue.");
    }

    public static void issueBook() {
        if (returnStack.isEmpty()) {
            System.out.println("❌ No books available to issue.");
            return;
        }
        if (issueQueue.isEmpty()) {
            System.out.println("❌ No students in the issue queue.");
            return;
        }

        Book book = returnStack.pop();
        Student student = issueQueue.poll();
        System.out.println("✅ Issued \"" + book.title + "\" to " + student + ".");
    }

    public static void viewReturnStack() {
        System.out.println("\n📚 Returned Books Stack:");
        if (returnStack.isEmpty()) {
            System.out.println(" - (empty)");
            return;
        }
        for (int i = returnStack.size() - 1; i >= 0; i--) {
            System.out.println(" - " + returnStack.get(i));
        }
    }

    public static void viewIssueQueue() {
        System.out.println("\n👥 Issue Queue:");
        if (issueQueue.isEmpty()) {
            System.out.println(" - (empty)");
            return;
        }
        for (Student student : issueQueue) {
            System.out.println(" - " + student);
        }
    }

    public static void main(String[] args) {
        // Sample data
        Book book1 = new Book(101, "1984", "George Orwell");
        Book book2 = new Book(102, "The Hobbit", "J.R.R. Tolkien");

        Student student1 = new Student("Alice");
        Student student2 = new Student("Bob");

        // Simulate some operations
        returnBook(book1);
        returnBook(book2);

        requestBook(student1);
        requestBook(student2);

        viewReturnStack();
        viewIssueQueue();

        issueBook();
        issueBook();
        issueBook();  // Should show no books available
    }
}
