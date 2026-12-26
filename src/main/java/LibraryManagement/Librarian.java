package LibraryManagement;

public class Librarian extends User  {

    public Librarian(String name) {
        super(name);
    }

    @Override
    public boolean canBarrow() {
        return false;
    }

    @Override
    public boolean ifEquals(User member) {
        return false;
    }

    @Override
    public void recordBarrow(LibraryItem item) {

    }

    @Override
    public void recordReturn(LibraryItem item) {

    }
}
