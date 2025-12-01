import java.util.*;

class Book {
    String title;
    boolean issued = false;
}

class Member {
    String name;
}

public class LibrarySystem {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();
        ArrayList<Member> members = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Book\n2. Add Member\n3. Issue Book\n4. Return Book\n5. List Books\n6. Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Book b = new Book();
                    System.out.print("Book title: ");
                    b.title = sc.next();
                    books.add(b);
                    break;

                case 2:
                    Member m = new Member();
                    System.out.print("Member name: ");
                    m.name = sc.next();
                    members.add(m);
                    break;

                case 3:
                    System.out.print("Enter book title: ");
                    String t = sc.next();
                    for (Book bk : books) {
                        if (bk.title.equals(t)) {
                            bk.issued = true;
                            System.out.println("Issued!");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter book title: ");
                    String rt = sc.next();
                    for (Book bk : books) {
                        if (bk.title.equals(rt)) {
                            bk.issued = false;
                            System.out.println("Returned!");
                        }
                    }
                    break;

                case 5:
                    for (Book bk : books) {
                        System.out.println(bk.title + " - " + (bk.issued ? "Issued" : "Available"));
                    }
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
