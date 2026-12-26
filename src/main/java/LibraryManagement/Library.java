package LibraryManagement;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<LibraryItem> items = new ArrayList<>();

    public void addItem(User user, LibraryItem item){
        if(item==null || user==null){
            System.out.println("Librarian and item are required");
            return;
        }
        if(!(user instanceof Librarian)){
            System.out.println(user.getName()+" is not a librarian not authorized to add books");
            return;
        }
        items.add(item);
        System.out.println(item.getTitle()+ " added by "+user.getName());
    }
}
