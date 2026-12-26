package LibraryManagement;

import java.util.ArrayList;
import java.util.List;

public class Member extends User {

    private int barrowedCount;

    private List<LibraryItem> barrowed;

    public int getBarrowedCount() {
        return barrowedCount;
    }

    public Member(String name) {
        super(name);
        barrowedCount = 0;
        barrowed = new ArrayList<LibraryItem>();
    }

    public void recordBarrow(LibraryItem item) {
        barrowedCount++;
        barrowed.add(item);
    }

    public void recordReturn(LibraryItem item) {
        barrowedCount--;
        barrowed.remove(item);
    }

    public boolean canBarrow() {
        return barrowedCount < 5;

    }

    public boolean ifEquals(User member) {
        return member.getUserId().equals(this.getUserId());

    }
}
