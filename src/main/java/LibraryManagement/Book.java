package LibraryManagement;

public class Book extends LibraryItem implements Lendable{
    private User barrowedBy;
    private LendingStates status = LendingStates.AVAILABLE;

    public Book(String title, String author){
        super(title, author);
    }

    public void lend(User member){
        if(!(member instanceof Member)){
            System.out.println("Error: Book does not belong to a member");
            return;
        }
        if(!member.canBarrow()){
           System.out.println("User can barrow only 5 items");
           return;
        }

        if(status.equals(LendingStates.LENT)){
            System.out.println("Item is not availbale");
            return;
        }
        barrowedBy = member;
        member.recordBarrow(this);
        status = LendingStates.LENT;
    }

    @Override
    public void returnItem(User member) {
        if(this.status.equals(LendingStates.AVAILABLE)){
          System.out.println(this.getTitle()+" is not given to any member");
          return;
        }
        if(barrowedBy == null){
            System.out.println(this.getTitle() + " does not belong to "+member.getName());
            return;
        }
        if(!(member instanceof Member)){
            System.out.println(this.getTitle() + " Book does not given to librarian");
            return;
        }
        if (!member.ifEquals(barrowedBy)) {
            System.out.println(this.getTitle() + " has barrowed by another user");
            return;
        }
        barrowedBy = null;
        member.recordReturn(Book.this);
        status = LendingStates.AVAILABLE;
        System.out.println(this.getTitle() + " has returned");
    }
}
