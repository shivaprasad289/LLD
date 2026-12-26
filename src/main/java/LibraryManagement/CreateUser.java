package LibraryManagement;

public class CreateUser {
    public static void main(String[] args) {
        User user1 = new Librarian("Jhon");
        System.out.println("User created: User Name = " + user1.getName()+" User Id = "+user1.getUserId());

        User user2 = new Member("Janardan");
        System.out.println("User created: User Name = " + user2.getName()+" User Id = "+user2.getUserId());

        LibraryItem book1 = new Book("Harry potter1", "Jacob");
        LibraryItem book2 = new Book("Harry potter2", "Jacob");
        LibraryItem book3 = new Book("Harry potter3", "Jacob");
        LibraryItem book4 = new Book("Harry potter4", "Jacob");
        LibraryItem book5 = new Book("Harry potter5", "Jacob");
        LibraryItem book6 = new Book("Harry potter6", "Jacob");
        LibraryItem book7 = new ReferenceBook("Harry potter7", "Jacob");

        Library lib = new Library();
        lib.addItem(user1, book1);
        lib.addItem(user2, book1);


//        book1.lend(user1);
//        book2.lend(user1);
//        book3.lend(user1);
//        book1.returnItem(user1);
//        book7.lend(user2);

//        User user3 = new Librarian(null);
//        System.out.println("User created: User Name = " + user3.getName()+" User Id = "+user2.getUserId());
    }
}
