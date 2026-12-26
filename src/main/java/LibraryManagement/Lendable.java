package LibraryManagement;

public interface Lendable {

    public void lend(User member);
    public void returnItem(User member);
}
