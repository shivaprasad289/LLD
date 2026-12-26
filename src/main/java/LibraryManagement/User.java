package LibraryManagement;

public abstract class User {
    final private String userId;
    private String name;
    private static int counter = 1;

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    User(String name) {
        this.userId = "U-"+counter++;
        if(name == null || name.equals(" ")){
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }

    public abstract boolean canBarrow();

    public abstract boolean ifEquals(User member);

    public abstract void  recordBarrow(LibraryItem item);

    public abstract void recordReturn(LibraryItem item);
}
