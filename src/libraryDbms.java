import java.util.*;

// Book class
class Book {
    private String bookId;
    private String title;
    private String author;
    private int quantity;

    public Book(String bookId, String title, String author, int quantity) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void displayInfo() {
        System.out.println("Book ID: " + bookId + ", Title: " + title +
                ", Author: " + author + ", Quantity: " + quantity);
    }
}

// Member class
class Member {
    private String memberId;
    private String name;
    private String contact;

    public Member(String memberId, String name, String contact) {
        this.memberId = memberId;
        this.name = name;
        this.contact = contact;
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getContact() { return contact; }

    public void displayInfo() {
        System.out.println("Member ID: " + memberId + ", Name: " + name + ", Contact: " + contact);
    }
}

// Library class
class Library {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private Map<String, List<String>> issuedBooks = new HashMap<>();

    // Add new book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added: " + book.getTitle());
    }

    // View all books
    public void viewAllBooks() {
        System.out.println("\n📖 All Books:");
        if (books.isEmpty()) {
            System.out.println("No books available.");
        }
        for (Book book : books) {
            book.displayInfo();
        }
    }

    // Register member
    public void registerMember(Member member) {
        members.add(member);
        System.out.println("✅ Member registered: " + member.getName());
    }

    // View all members
    public void viewAllMembers() {
        System.out.println("\n👥 All Members:");
        if (members.isEmpty()) {
            System.out.println("No members registered.");
        }
        for (Member member : members) {
            member.displayInfo();
        }
    }

    // Issue book
    public void issueBook(String bookId, String memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book != null && member != null && book.getQuantity() > 0) {
            book.setQuantity(book.getQuantity() - 1);
            issuedBooks.computeIfAbsent(memberId, k -> new ArrayList<>()).add(bookId);
            System.out.println("📌 Book issued: " + book.getTitle() + " to " + member.getName());
        } else {
            System.out.println("❌ Book not available or invalid details.");
        }
    }

    // Return book
    public void returnBook(String bookId, String memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book != null && member != null) {
            List<String> borrowed = issuedBooks.get(memberId);
            if (borrowed != null && borrowed.remove(bookId)) {
                book.setQuantity(book.getQuantity() + 1);
                System.out.println("🔄 Book returned: " + book.getTitle() + " by " + member.getName());
            } else {
                System.out.println("❌ This book was not borrowed by " + member.getName());
            }
        }
    }

    // View issued books
    public void viewIssuedBooks() {
        System.out.println("\n📌 Issued Books:");
        if (issuedBooks.isEmpty()) {
            System.out.println("No books issued yet.");
        }
        for (Map.Entry<String, List<String>> entry : issuedBooks.entrySet()) {
            Member member = findMember(entry.getKey());
            System.out.println("Member: " + member.getName());
            for (String bookId : entry.getValue()) {
                Book book = findBook(bookId);
                if (book != null) book.displayInfo();
            }
        }
    }

    // Helper methods
    private Book findBook(String id) {
        for (Book b : books) if (b.getBookId().equals(id)) return b;
        return null;
    }

    private Member findMember(String id) {
        for (Member m : members) if (m.getMemberId().equals(id)) return m;
        return null;
    }
}

// Main class with switch-case menu
public class libraryDbms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n===== 📚 Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Register Member");
            System.out.println("4. View All Members");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. View Issued Books");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Book ID: ");
                    String bookId = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    library.addBook(new Book(bookId, title, author, qty));
                }
                case 2 -> library.viewAllBooks();
                case 3 -> {
                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine();
                    library.registerMember(new Member(memberId, name, contact));
                }
                case 4 -> library.viewAllMembers();
                case 5 -> {
                    System.out.print("Enter Book ID to issue: ");
                    String bookId = sc.nextLine();
                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();
                    library.issueBook(bookId, memberId);
                }
                case 6 -> {
                    System.out.print("Enter Book ID to return: ");
                    String bookId = sc.nextLine();
                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();
                    library.returnBook(bookId, memberId);
                }
                case 7 -> library.viewIssuedBooks();
                case 8 -> System.out.println("🚪 Exiting... Goodbye!");
                default -> System.out.println("❌ Invalid choice, try again.");
            }
        } while (choice != 8);

        sc.close();
    }
}
