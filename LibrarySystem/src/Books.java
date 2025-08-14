public class Books extends LibraryItems{
    private String author;
    private int pages;
    private int totalItems;
    private int totalStudents;

    public Books(String author, String pages, int totalStudents,int totalItems,boolean available) {
        super(author, pages, available);
    }

    public void Book(String author, int pages, int totalItems, int totalStudents) {
        this.author = author;
        this.pages = pages;
        this.totalItems = totalItems;
        this.totalStudents = totalStudents;
    }
    public String getAuthor() {
        return author;

    }
    public int getPages() {
        return pages;
    }
    public int getTotalItems() {
        return totalItems;
    }
    public int getTotalStudents() {
        return totalStudents;
    }

    public void displayInfo(){
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println("BOOK - ID" + getId());
        System.out.println("Title:" + getTittle());
        System.out.println("Available:" + (isAvailable()?"Yes":"No"));
        System.out.println("Available Books:");
        System.out.println("Total items in Library:" + totalItems);
        System.out.println("Total Students:" + totalStudents);
    }
}
