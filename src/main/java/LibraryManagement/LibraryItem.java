package LibraryManagement;

public abstract class LibraryItem {

    private String title;

    private String author;

    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }

    LibraryItem(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public abstract void lend(User user);
    public abstract void returnItem(User user);
}
