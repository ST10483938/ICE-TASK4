public abstract class LibraryItems {
    private String id;
    private String tittle;
    private boolean available;

    public LibraryItems(String id, String tittle, boolean available) {
        this.id = id;
        this.tittle = tittle;
        this.available = true;
    }

    public String getId() {
        return id;
    }

    public String getTittle() {
        return tittle;
    }
    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayInfo(){
        System.out.println("ID: " + id);
        System.out.println("Title: " + tittle);
        System.out.println("Available: " + (available?"Yes":"No"));
    }

}


