package LibraryManagement;

public class ReferenceBook extends LibraryItem {
    public ReferenceBook(String title, String author) {
        super(title, author);
    }

    @Override
    public void lend(User user) {
        System.out.println(this.getTitle() + " is a reference book not available for barrowing");
    }

    @Override
    public void returnItem(User user) {
        System.out.println(this.getTitle()+" is a reference book not given to any member. It can't be return");
    }
}
