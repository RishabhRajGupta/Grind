package exercise2;

/*
Implement a BookCopy class. A new copy starts available. 
borrow() returns true and marks it borrowed if it was available. 
Borrowing an already borrowed copy returns false. returnBook() makes 
a borrowed copy available again and returns true. Returning an already 
available copy returns false. Expose isAvailable() so callers can check 
its state.
*/
public class BookCopy {
    private final String name;
    private boolean available = true;

    public BookCopy(String name) {
        this.name = name;       
    }

    public boolean borrow(){
        if(isAvailable()){
            available = false;
            System.out.println("Book " + name + " has been borrowed successfully");
            return true;
        }
        return false;
    }

    public boolean returnBook(){
        if(!isAvailable()){
            available = true;
            System.out.println("Book " + name + " has been returned successfully");
            return true;
        }
        return false;
    }

    public boolean isAvailable(){
        return available;
    }
    
}
