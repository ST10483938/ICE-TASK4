public class DVD extends LibraryItems{
    private String director;
    private int duration;

    public DVD(String id, String tittle, boolean available) {
        super(id, tittle, available);
    }


    public void DVD(String director, int duration) {
        this.director = director;
        this.duration = duration;
    }

    public String getDirector() {
        return director;
    }

    public int getDuration() {
        return duration;
    }

    public void displayInfo(){
        System.out.println("Title: " + getTittle());
        System.out.println("DVD - ID" + getId());
        System.out.println("Director: " + director);
        System.out.println("Duration: " + duration + " minute(s)");
        System.out.println("Available:" + (isAvailable()?"Yes":"No"));
    }
}


